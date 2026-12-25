package com.github.ysbbbbbb.kaleidoscopetavern.blockentity.brew;

import com.github.ysbbbbbb.kaleidoscopetavern.api.blockentity.IBarrel;
import com.github.ysbbbbbb.kaleidoscopetavern.api.event.BarrelTapEvent;
import com.github.ysbbbbbb.kaleidoscopetavern.block.brew.BarrelBlock;
import com.github.ysbbbbbb.kaleidoscopetavern.blockentity.BaseBlockEntity;
import com.github.ysbbbbbb.kaleidoscopetavern.crafting.container.BarrelRecipeContainer;
import com.github.ysbbbbbb.kaleidoscopetavern.crafting.recipe.BarrelRecipe;
import com.github.ysbbbbbb.kaleidoscopetavern.crafting.serializer.BarrelRecipeSerializer;
import com.github.ysbbbbbb.kaleidoscopetavern.init.ModBlocks;
import com.github.ysbbbbbb.kaleidoscopetavern.init.ModItems;
import com.github.ysbbbbbb.kaleidoscopetavern.init.ModRecipes;
import com.github.ysbbbbbb.kaleidoscopetavern.item.BottleBlockItem;
import com.github.ysbbbbbb.kaleidoscopetavern.util.fluids.FluidUtils;
import com.github.ysbbbbbb.kaleidoscopetavern.util.ItemUtils;
import com.github.ysbbbbbb.kaleidoscopetavern.util.fluids.CustomFluidTank;
import com.github.ysbbbbbb.kaleidoscopetavern.util.forge.IItemHandler;
import com.github.ysbbbbbb.kaleidoscopetavern.util.forge.ItemHandlerHelper;
import com.github.ysbbbbbb.kaleidoscopetavern.util.forge.ItemStackHandler;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidConstants;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetActionBarTextPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.StringUtil;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static net.minecraft.world.level.block.state.properties.BlockStateProperties.HORIZONTAL_FACING;
import static net.minecraft.world.level.block.state.properties.BlockStateProperties.WATERLOGGED;

@SuppressWarnings("UnstableApiUsage")
public class BarrelBlockEntity extends BaseBlockEntity implements IBarrel {
    /**
     * 酒桶检查时间，每 5s 检查一次，选取最接近的质数，避免与其他周期性事件同时发生，导致性能问题
     */
    private static final int CHECK_INTERVAL = 97;

    private boolean freeTapConsumption;

    /**
     * 配方缓存
     */
    private final RecipeManager.CachedCheck<BarrelRecipeContainer, BarrelRecipe> quickCheck = RecipeManager.createCheck(ModRecipes.BARREL_RECIPE);

    /**
     * 酒桶的物品槽，大小固定为 4 组
     */
    private final ItemStackHandler ingredients = new ItemStackHandler(MAX_ITEM_SLOTS) {
        @Override
        protected void onContentsChanged(int slot) {
            // 物品槽内容改变时，需要强制刷新状态，以便客户端同步
            refresh();
        }

        @Override
        public int getSlotLimit(int slot) {
            // 最大只运行 16 个物品，防止玩家浪费
            return 16;
        }
    };

    /**
     * 输出的物品栏，大小只有 1 槽位，只有在发酵完成后才会有物品输出
     * <p>
     * 此物品仅用于计数和显示，不会直接输出
     */
    private final ItemStackHandler output = new ItemStackHandler(1);

    /**
     * 酒桶的液体槽，大小固定为 4 桶
     */
    private final CustomFluidTank fluid = new CustomFluidTank(toTransferAmount(), this::refresh);
    /**
     * 酒桶开盖状态，只有关闭盖子才会进行发酵判定
     */
    private boolean open = true;
    /**
     * 发酵等级，没有开始酿造时为 0，每过单位时间增加 1，达到 7 时为最高品质
     */
    private int brewLevel = BREWING_NOT_STARTED;
    /**
     * 当前正在进行的酿造配方 ID，只有在发酵过程中才会有值，用于快捷访问配方信息
     */
    private @Nullable ResourceLocation recipeId = null;
    /**
     * 到达下一个阶段的剩余时间，单位为 tick，每过一个 tick 减少 1，当达到 0 时进入下一个阶段
     */
    private int brewTime = -1;

    public BarrelBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlocks.BARREL_BE, pos, state);
    }

    public void tick(Level level) {
        // 盖子打开时，不进行任何 tick
        if (open) {
            BlockState blockState = level.getBlockState(this.worldPosition.above());
            // 在水中木桶会被灌满水
            if (blockState.getBlock() instanceof BarrelBlock && blockState.getValue(WATERLOGGED) && this.getFluid().getFluidAmountMb() < MAX_FLUID_AMOUNT) {
                this.getFluid().fill(FluidVariant.of(Fluids.WATER), 4000, CustomFluidTank.FluidAction.EXECUTE);
            }
            return;
        }

        // 满级，不进任何 tick
        if (this.isMaxBrewLevel()) {
            return;
        }

        // 每 5s 检查一次
        // 不同酒桶错开检查时间，避免同时检查导致的性能问题
        int offset = this.hashCode() % CHECK_INTERVAL + CHECK_INTERVAL;
        long tick = level.getGameTime() + offset;
        if (tick % CHECK_INTERVAL != 0) {
            return;
        }

        // 如果已经开始酿造了
        if (this.isBrewing()) {
            // 自减发酵时间
            if (brewTime > 0) {
                brewTime -= CHECK_INTERVAL;
                this.refresh();
                return;
            }

            // 如果发酵时间小于等于 0，进入下一个阶段
            brewLevel = Math.min(brewLevel + 1, BREWING_FINISHED);
            // 下一次的发酵时间
            brewTime = this.getBrewTimeForLevel();
            this.refresh();
            return;
        }

        // 如果还没有开始酿造，检查是否满足开始条件，满足则进入第一个阶段
        // 先检查流体
        if (fluid.getFluidAmountMb() < MAX_FLUID_AMOUNT) {
            // 流体不符合，不发酵
            return;
        }
        // 检查配方
        BarrelRecipeContainer container = new BarrelRecipeContainer(ingredients, fluid);
        quickCheck.getRecipeFor(container, level).ifPresentOrElse(recipe -> {
            ItemStack assemble = recipe.assemble(container, level.registryAccess());
            output.setStackInSlot(0, assemble);
            recipeId = recipe.id();
            brewLevel = BREWING_STARTED;
            brewTime = this.getBrewTimeForLevel();
            this.clearItemsAndFluid();
            this.refresh();
        }, () -> {
            ItemStack assemble = new ItemStack(ModItems.VINEGAR, 16);
            output.setStackInSlot(0, assemble);
            recipeId = BarrelRecipeSerializer.EMPTY_RECIPE_ID;
            brewLevel = BREWING_STARTED;
            brewTime = this.getBrewTimeForLevel();
            this.clearItemsAndFluid();
            this.refresh();
        });
    }

    public int getBrewTimeForLevel() {
        if (this.recipeId == null || this.recipeId.equals(BarrelRecipeSerializer.EMPTY_RECIPE_ID)) {
            return BarrelRecipeSerializer.DEFAULT_UNIT_TIME * this.brewLevel;
        }
        // 如果已经达到最高品质了，就不需要再发酵了，返回 -1 代表不需要再发酵了
        if (this.isMaxBrewLevel()) {
            return -1;
        }
        if (this.level instanceof ServerLevel serverLevel) {
            var recipeOpt = serverLevel.getRecipeManager().byKey(this.recipeId);
            if (recipeOpt.isPresent() && recipeOpt.get() instanceof BarrelRecipe barrelRecipe) {
                return barrelRecipe.unitTime() * this.brewLevel;
            }
        }
        return BarrelRecipeSerializer.DEFAULT_UNIT_TIME * this.brewLevel;
    }

    public void clearItemsAndFluid() {
        // 清空物品槽和液体槽
        for (int i = 0; i < this.ingredients.getSlots(); i++) {
            if (this.ingredients.getStackInSlot(i).isEmpty()) {
                continue;
            }
            this.ingredients.setStackInSlot(i, ItemStack.EMPTY);
        }
        FluidVariant variant = this.fluid.getFluidVariant();
        long amount = this.fluid.getFluidAmountTransfer();
        if (variant.isBlank() || amount <= 0) {
            return;
        }
        try (Transaction transaction = Transaction.openOuter()) {
            this.fluid.extract(variant, amount, transaction);
            transaction.commit();
        }
    }

    @Override
    public boolean openLid(@Nullable LivingEntity user) {
        // 先判断当前是否处于发酵状态，发酵状态下无法打开盖子
        if (this.isBrewing()) {
            this.tip(user, "brewing_unable_to_open");
            return false;
        }
        // 切换开盖状态
        this.open = true;
        this.refresh();
        if (this.level != null) {
            // 因为盖子在酒桶上方两格，所以声音位置需要上移两格
            BlockPos pos = this.getBlockPos().above(2);
            this.level.playSound(null, pos, SoundEvents.BARREL_OPEN, SoundSource.BLOCKS);
        }
        return true;
    }

    @Override
    public boolean closeLid(@Nullable LivingEntity user) {
        // 关盖子没有限制
        this.open = false;
        this.refresh();
        if (this.level != null) {
            // 因为盖子在酒桶上方两格，所以声音位置需要上移两格
            BlockPos pos = this.getBlockPos().above(2);
            this.level.playSound(null, pos, SoundEvents.BARREL_OPEN, SoundSource.BLOCKS);
        }
        return true;
    }

    @Override
    public boolean addIngredient(@Nullable LivingEntity user, ItemStack stack) {
        // 盖子必须打开才能添加物品
        if (!open) {
            return false;
        }
        // 处于发酵状态时无法添加物品
        if (this.isBrewing()) {
            return false;
        }
        // 流体没有装满不允许添加物品
        if (fluid.getFluidAmountMb() < MAX_FLUID_AMOUNT) {
            this.tip(user, "add_ingredient_fluid_not_full");
            return false;
        }
        int count = stack.getCount();
        // 只尝试放入 16 个
        ItemStack remaining = this.addIngredientOnce(this.ingredients, stack.copy(), false);
        // 如果数量发生了变化，代表成功添加了部分或全部物品
        if (remaining.getCount() < count) {
            // 不需要刷新，因为 items 内部会调用 onContentsChanged 来刷新状态
            if (user != null) {
                user.playSound(SoundEvents.ITEM_FRAME_ADD_ITEM);
            }
            ItemUtils.consume(stack, user, count - remaining.getCount());
            return true;
        }
        this.tip(user, "add_ingredient_no_space");
        return false;
    }

    /**
     * 单次投料逻辑，会优先放置到已有相同物品的槽位
     * 然后放置成功一次后，立即返回，而不是继续尝试放置，避免一次性放入过多物品
     */
    public ItemStack addIngredientOnce(IItemHandler inventory, ItemStack stack, boolean simulate) {
        if (stack.isEmpty()) {
            return stack;
        }

        // 不可堆叠的物品，直接尝试放入任意空槽
        if (!stack.isStackable()) {
            return ItemHandlerHelper.insertItem(inventory, stack, simulate);
        }

        int slots = inventory.getSlots();
        int beforeCount = stack.getCount();

        // 优先尝试合并到已有相同物品的槽位
        for (int i = 0; i < slots; i++) {
            ItemStack slot = inventory.getStackInSlot(i);
            if (ItemHandlerHelper.canItemStacksStackRelaxed(slot, stack)) {
                stack = inventory.insertItem(i, stack, simulate);
                // 放置成功一次后，立即返回，避免一次性放入过多物品
                if (stack.getCount() < beforeCount) {
                    return stack;
                }
            }
        }

        // 没有可合并的槽位，找第一个空槽放入
        if (!stack.isEmpty()) {
            for (int i = 0; i < slots; i++) {
                if (inventory.getStackInSlot(i).isEmpty()) {
                    // 放置到空槽后，立即返回，避免一次性放入过多物品
                    return inventory.insertItem(i, stack, simulate);
                }
            }
        }

        return stack;
    }

    @Override
    public boolean removeIngredient(@NotNull LivingEntity user) {
        // 盖子必须打开才能移除物品
        if (!open) {
            return false;
        }
        // 处于发酵状态时无法移除物品
        if (this.isBrewing()) {
            return false;
        }
        // 倒序遍历物品槽，优先移除最后一个槽的物品
        for (int i = this.ingredients.getSlots() - 1; i >= 0; i--) {
            ItemStack stack = this.ingredients.getStackInSlot(i);
            // 找到一个非空的槽，移除其中的物品
            if (!stack.isEmpty()) {
                // 不需要刷新，因为 items 内部会调用 onContentsChanged 来刷新状态
                ItemStack removed = this.ingredients.extractItem(i, stack.getCount(), false);
                user.playSound(SoundEvents.ITEM_FRAME_REMOVE_ITEM);
                ItemUtils.getItemToLivingEntity(user, removed);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean addFluid(@NotNull LivingEntity user, ItemStack stack) {
        // 盖子必须打开才能添加液体
        if (!open) {
            return false;
        }
        // 处于发酵状态时无法添加液体
        if (this.isBrewing()) {
            return false;
        }
        // 有物品时，必须先移除物品才能添加液体
        for (int i = 0; i < this.ingredients.getSlots(); i++) {
            if (!this.ingredients.getStackInSlot(i).isEmpty()) {
                this.tip(user, "add_fluid_ingredient_not_empty");
                return false;
            }
        }
        // 开始把容器中的流体转移到酒桶里
        return FluidUtils.emptyItem(user, stack, this.fluid, MAX_FLUID_AMOUNT);
    }

    @Override
    public boolean removeFluid(@NotNull LivingEntity user, ItemStack stack) {
        // 盖子必须打开才能移除液体
        if (!open) {
            return false;
        }
        // 处于发酵状态时无法移除液体
        if (this.isBrewing()) {
            return false;
        }
        // 有物品时，必须先移除物品才能移除液体
        for (int i = 0; i < this.ingredients.getSlots(); i++) {
            if (!this.ingredients.getStackInSlot(i).isEmpty()) {
                this.tip(user, "remove_fluid_ingredient_not_empty");
                return false;
            }
        }
        // 开始把酒桶中的流体转移到容器里
        return FluidUtils.fillItem(user, stack, this.fluid, MAX_FLUID_AMOUNT);
    }

    @Override
    public void load(@NotNull CompoundTag tag) {
        super.load(tag);
        this.ingredients.deserializeNBT(tag.getCompound("items"));
        this.output.deserializeNBT(tag.getCompound("output"));
        this.fluid.readFromNBT(tag.getCompound("fluid"));
        this.open = tag.getBoolean("open");
        this.brewLevel = BottleBlockItem.clampBrewLevel(tag.getInt("brew_level"));

        if (tag.contains("recipe_id")) {
            this.recipeId = new ResourceLocation(tag.getString("recipe_id"));
        } else {
            this.recipeId = null;
        }

        this.brewTime = tag.getInt("brew_time");
    }

    @Override
    protected void saveAdditional(@NotNull CompoundTag tag) {
        super.saveAdditional(tag);
        tag.put("items", this.ingredients.serializeNBT());
        tag.put("output", this.output.serializeNBT());
        tag.put("fluid", this.fluid.writeToNBT(new CompoundTag()));
        tag.putBoolean("open", this.open);
        tag.putInt("brew_level", this.getBrewLevel());

        if (this.recipeId != null) {
            tag.putString("recipe_id", this.recipeId.toString());
        }

        tag.putInt("brew_time", this.brewTime);
    }

    public void tip(@Nullable LivingEntity entity, String key) {
        if (entity instanceof ServerPlayer player) {
            Component message = Component.translatable("message.kaleidoscope_tavern.barrel.%s".formatted(key));
            player.sendSystemMessage(message, true);
        }
    }

    @Override
    public boolean isBrewing() {
        return brewLevel >= BREWING_STARTED;
    }

    @Override
    public boolean isMaxBrewLevel() {
        return brewLevel >= BREWING_FINISHED;
    }

    private @Nullable Ingredient getCurrentCarrier(Level level) {
        if (this.recipeId == null || this.recipeId.equals(BarrelRecipeSerializer.EMPTY_RECIPE_ID)) {
            return Ingredient.of(ModItems.EMPTY_BOTTLE);
        }
        return level.getRecipeManager().byKey(this.recipeId).map(recipe -> {
            if (recipe instanceof BarrelRecipe barrelRecipe) {
                return barrelRecipe.carrier();
            }
            return null;
        }).orElse(null);
    }

    /**
     * 能否使用水龙头取出酒
     *
     * @param tapPos 水龙头所处的位置
     */
    @Override
    public boolean canTapExtract(Level level, BlockPos tapPos, @Nullable LivingEntity user) {
        // 检查是否处于酿造状态
        if (!this.isBrewing()) {
            this.tip(user, "tap_extract_not_brewing");
            return false;
        }
        // 桶是不是已经空了
        if (output.getStackInSlot(0).isEmpty()) {
            this.tip(user, "tap_extract_empty");
            return false;
        }
        // 容器必须存在
        Ingredient carrier = this.getCurrentCarrier(level);
        if (carrier == null) {
            this.tip(user, "tap_extract_invalid_container");
            return false;
        }

        Block below = level.getBlockState(tapPos.below()).getBlock();
        ItemStack belowStack = below.asItem().getDefaultInstance();

        // 先检查水龙头下方方块是否是合法容器
        if (!belowStack.isEmpty() && carrier.test(belowStack)) {
            return true;
        }
        // 其次检查物品实体
        if (this.findCarrierEntity(level, tapPos, carrier) != null) {
            return true;
        }

        // 最后错误提示
        this.tip(user, below == Blocks.AIR ? "tap_extract_empty_container" : "tap_extract_invalid_container");
        return false;
    }

    /**
     * 提示酿造信息
     */
    public void tipBrewInfo(@Nullable LivingEntity entity) {
        if (!(entity instanceof ServerPlayer player)) {
            return;
        }

        ItemStack result = output.getStackInSlot(0);
        Component resultText = result.getHoverName();
        Component levelText = Component.translatable("message.kaleidoscope_tavern.barrel.brew_level.%d".formatted(this.brewLevel));

        if (!this.isBrewing()) {
            Component message = Component.translatable("message.kaleidoscope_tavern.barrel.not_brewing");
            player.connection.send(new ClientboundSetActionBarTextPacket(message));
            return;
        }

        if (this.isMaxBrewLevel()) {
            Component message = Component.translatable("message.kaleidoscope_tavern.barrel.brew_info.full", resultText, result.getCount(), levelText);
            player.connection.send(new ClientboundSetActionBarTextPacket(message));
            return;
        }

        Component timeText = Component.literal(StringUtil.formatTickDuration(Math.max(this.brewTime, 0)));
        Component message = Component.translatable("message.kaleidoscope_tavern.barrel.brew_info.next", resultText, result.getCount(), levelText, timeText);
        player.connection.send(new ClientboundSetActionBarTextPacket(message));
    }

    @Override
    public void doTapExtract(Level level, BlockPos tapPos) {
        // 检查是否处于酿造状态
        if (!this.isBrewing()) {
            return;
        }
        // 桶是不是已经空了
        if (output.getStackInSlot(0).isEmpty()) {
            return;
        }
        BarrelTapEvent event = new BarrelTapEvent(level, this.getBlockPos(), tapPos, this.getBlockState());
        event.post();
        this.freeTapConsumption = event.isFreeConsumption();
        try {
            // 酿醋
            if (this.recipeId == null || this.recipeId.equals(BarrelRecipeSerializer.EMPTY_RECIPE_ID)) {
                this.transform(level, tapPos, Ingredient.of(ModItems.EMPTY_BOTTLE), ModItems.VINEGAR.getDefaultInstance());
                return;
            }
            // 查询配方
            level.getRecipeManager().byKey(this.recipeId).ifPresentOrElse(recipe -> {
                if (recipe instanceof BarrelRecipe barrelRecipe) {
                    this.transform(level, tapPos, barrelRecipe.carrier(), barrelRecipe.result());
                } else {
                    // 不是 BarrelRecipe？虽然不太可能，但是变成醋吧
                    this.transform(level, tapPos, Ingredient.of(ModItems.EMPTY_BOTTLE), ModItems.VINEGAR.getDefaultInstance());
                }
            }, () -> {
                // 没有找到配方，变成醋
                this.transform(level, tapPos, Ingredient.of(ModItems.EMPTY_BOTTLE), ModItems.VINEGAR.getDefaultInstance());
            });
        } finally {
            this.freeTapConsumption = false;
        }
    }

    private void transform(Level level, BlockPos tapPos, Ingredient carrier, ItemStack result) {
        BlockPos below = tapPos.below();
        BlockState belowState = level.getBlockState(below);
        ItemStack belowStack = belowState.getBlock().asItem().getDefaultInstance();
        if (!belowStack.isEmpty() && carrier.test(belowStack)) {
            this.transformPlacedCarrier(level, below, belowState, result);
            return;
        }

        ItemEntity carrierEntity = this.findCarrierEntity(level, tapPos, carrier);
        if (carrierEntity != null) {
            this.transformItemCarrier(level, below, carrierEntity, result);
        }
    }

    private @Nullable ItemEntity findCarrierEntity(Level level, BlockPos tapPos, Ingredient carrier) {
        AABB box = new AABB(tapPos.below());
        return level.getEntitiesOfClass(ItemEntity.class, box, entity -> carrier.test(entity.getItem()))
                .stream()
                .findFirst()
                .orElse(null);
    }

    private void transformPlacedCarrier(Level level, BlockPos below, BlockState belowState, ItemStack result) {
        ItemStack stack = this.extractOneOutput(result);
        if (stack.isEmpty()) {
            return;
        }

        if (stack.getItem() instanceof BottleBlockItem bottleBlockItem) {
            this.placeBottleResult(level, below, belowState, bottleBlockItem);
        } else if (stack.getItem() instanceof BlockItem blockItem) {
            this.placeBlockResult(level, below, belowState, blockItem);
        } else {
            level.removeBlock(below, false);
            this.dropResult(level, below, stack);
        }

        this.resetIfOutputEmpty();
    }

    private void transformItemCarrier(Level level, BlockPos below, ItemEntity carrierEntity, ItemStack result) {
        ItemStack stack = this.extractOneOutput(result);
        if (stack.isEmpty()) {
            return;
        }

        ItemStack carrierStack = carrierEntity.getItem();
        carrierStack.shrink(1);
        if (carrierStack.isEmpty()) {
            carrierEntity.discard();
        } else {
            carrierEntity.setItem(carrierStack);
        }

        BlockState belowState = level.getBlockState(below);
        if (belowState.isAir() && stack.getItem() instanceof BottleBlockItem bottleBlockItem) {
            this.placeBottleResult(level, below, belowState, bottleBlockItem);
        } else if (belowState.isAir() && stack.getItem() instanceof BlockItem blockItem) {
            this.placeBlockResult(level, below, belowState, blockItem);
        } else {
            this.dropResult(level, below, stack);
        }

        this.resetIfOutputEmpty();
    }

    private ItemStack extractOneOutput(ItemStack result) {
        if (this.freeTapConsumption) {
            this.freeTapConsumption = false;
            ItemStack resultStack = result.copy();
            resultStack.setCount(1);
            if (resultStack.getItem() instanceof BottleBlockItem bottleBlockItem) {
                resultStack = bottleBlockItem.getFilledStack(this.getBrewLevel());
            }
            return resultStack;
        }

        // 取出一个成品，仅用于计数，实际产物由配方 result 决定
        ItemStack stack = output.extractItem(0, 1, false);
        if (!stack.isEmpty()) {
            // 刷新状态
            this.refresh();
        }

        if (stack.isEmpty()) {
            return ItemStack.EMPTY;
        }
        ItemStack resultStack = result.copy();
        resultStack.setCount(1);
        if (resultStack.getItem() instanceof BottleBlockItem bottleBlockItem) {
            resultStack = bottleBlockItem.getFilledStack(this.getBrewLevel());
        }
        return resultStack;
    }

    @Override
    public ItemStackHandler getIngredient() {
        return ingredients;
    }

    @Override
    public CustomFluidTank getFluid() {
        return fluid;
    }

    // 换算到Fabric的液体计量单位，单位为桶，应该是4桶
    private static long toTransferAmount() {
        if (IBarrel.MAX_FLUID_AMOUNT <= 0) {
            return 0;
        }
        return (long) IBarrel.MAX_FLUID_AMOUNT * FluidConstants.BUCKET / (long) CustomFluidTank.MB_PER_BUCKET;
    }

    private void placeBottleResult(Level level, BlockPos below, BlockState belowState, BottleBlockItem result) {
        // 将方块变成对应的酒瓶
        BlockState state = result.getBlock().defaultBlockState();
        if (state.hasProperty(HORIZONTAL_FACING) && belowState.hasProperty(HORIZONTAL_FACING)) {
            state = state.setValue(HORIZONTAL_FACING, belowState.getValue(HORIZONTAL_FACING));
        }
        level.setBlockAndUpdate(below, state);

        // 存入对应等级的酒类
        ItemStack filledStack = result.getFilledStack(this.getBrewLevel());
        if (level.getBlockEntity(below) instanceof DrinkBlockEntity drinkBlock) {
            drinkBlock.addItem(filledStack);
        }
    }

    private void placeBlockResult(Level level, BlockPos below, BlockState belowState, BlockItem result) {
        BlockState state = result.getBlock().defaultBlockState();
        if (state.hasProperty(HORIZONTAL_FACING) && belowState.hasProperty(HORIZONTAL_FACING)) {
            state = state.setValue(HORIZONTAL_FACING, belowState.getValue(HORIZONTAL_FACING));
        }
        level.setBlockAndUpdate(below, state);
    }

    private void resetIfOutputEmpty() {
        // 如果此时桶已经空了，那么就重置酒桶状态，准备下一轮酿造
        if (output.getStackInSlot(0).isEmpty()) {
            this.clearItemsAndFluid(); // 以防万一，再次清空物品槽和液体槽
            this.recipeId = null;
            this.brewLevel = BREWING_NOT_STARTED;
            this.brewTime = -1;
            this.refresh();
        }
    }

    private void dropResult(Level level, BlockPos below, ItemStack stack) {
        ItemEntity itemEntity = new ItemEntity(
                level,
                below.getX() + 0.5,
                below.getY() + 0.5,
                below.getZ() + 0.5,
                stack
        );
        itemEntity.setDefaultPickUpDelay();
        level.addFreshEntity(itemEntity);
    }


    @Override
    public void setOpen(boolean open) {
        this.open = open;
    }

    @Override
    public boolean isOpen() {
        return open;
    }

    @Override
    public int getBrewLevel() {
        return BottleBlockItem.clampBrewLevel(this.brewLevel);
    }

    @Override
    public int getBrewTime() {
        return brewTime;
    }

    @Override
    public ItemStackHandler getOutput() {
        return output;
    }

    @Nullable
    @Override
    public ResourceLocation getRecipeId() {
        return recipeId;
    }

    @Deprecated
    public void setBrewLevel(int brewLevel) {
        this.brewLevel = BottleBlockItem.clampBrewLevel(brewLevel);
    }

    @Deprecated
    public void setRecipeId(@Nullable ResourceLocation recipeId) {
        this.recipeId = recipeId;
    }

    @Deprecated
    public void setBrewTime(int brewTime) {
        this.brewTime = brewTime;
    }
}
