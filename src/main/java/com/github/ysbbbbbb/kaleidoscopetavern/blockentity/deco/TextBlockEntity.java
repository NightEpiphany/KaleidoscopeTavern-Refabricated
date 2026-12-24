package com.github.ysbbbbbb.kaleidoscopetavern.blockentity.deco;

import com.github.ysbbbbbb.kaleidoscopetavern.blockentity.BaseBlockEntity;
import com.github.ysbbbbbb.kaleidoscopetavern.network.message.TextOpenS2CMessage;
import com.github.ysbbbbbb.kaleidoscopetavern.util.TextAlignment;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public abstract class TextBlockEntity extends BaseBlockEntity {
    private static final int EDIT_TIMEOUT_TICKS = 30 * 20;

    /**
     * 正在编辑这个写字板的玩家的 UUID
     */
    protected @Nullable UUID playerWhoMayEdit = null;
    private @Nullable UUID editSession;
    private long editExpiresAt;

    /**
     * 这个写字板上的文本内容，默认为空字符串
     */
    protected String text = StringUtils.EMPTY;
    /**
     * 这个写字板上的文本颜色，默认为白色
     */
    protected DyeColor color = DyeColor.WHITE;
    /**
     * 文本对齐方式，默认为居中
     */
    protected TextAlignment textAlignment = TextAlignment.CENTER;
    /**
     * 这个写字板是否被打蜡了（无法被再次修改），默认为 false
     */
    protected boolean isWaxed = false;
    /**
     * 这个写字板是否在发光（文本会发光），默认为 false
     */
    protected boolean isGlowing = false;

    public TextBlockEntity(BlockEntityType<?> entityType, BlockPos pos, BlockState state) {
        super(entityType, pos, state);
    }

    public static void tick(Level level, BlockPos pos, BlockState state, TextBlockEntity be) {
        be.releaseExpiredEditor(level.getGameTime());
    }

    private void releaseExpiredEditor(long now) {
        if (playerWhoMayEdit != null && (now >= editExpiresAt || isWaxed() || playerIsTooFarAwayToEdit(playerWhoMayEdit))) {
            setPlayerWhoMayEdit(null);
        }
    }

    public boolean hasActiveEditor(Level level) {
        releaseExpiredEditor(level.getGameTime());
        return playerWhoMayEdit != null;
    }

    public boolean validateEditor(ServerPlayer player, UUID session) {
        long now = player.level().getGameTime();
        releaseExpiredEditor(now);
        if (!player.getUUID().equals(playerWhoMayEdit) || !session.equals(editSession)) {
            return false;
        }
        editExpiresAt = now + EDIT_TIMEOUT_TICKS;
        return true;
    }

    public static ItemInteractionResult onItemUse(Level level, TextBlockEntity textBlock, Player player, InteractionHand hand) {
        BlockPos pos = textBlock.getBlockPos();

        // 如果玩家距离太远了，就不允许编辑
        if (textBlock.playerIsTooFarAwayToEdit(player.getUUID())) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        // 如果打蜡了，就不允许编辑
        if (textBlock.isWaxed()) {
            level.playSound(null, pos, SoundEvents.WAXED_SIGN_INTERACT_FAIL, SoundSource.BLOCKS);
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }

        if (!(level instanceof ServerLevel) || textBlock.hasActiveEditor(level)) {
            return ItemInteractionResult.SUCCESS;
        }

        ItemStack itemInHand = player.getItemInHand(hand);

        // 染料
        if (itemInHand.getItem() instanceof DyeItem dyeItem) {
            DyeColor newColor = dyeItem.getDyeColor();
            if (newColor != textBlock.getColor()) {
                textBlock.setColor(newColor);
                textBlock.refresh();
                level.playSound(null, pos, SoundEvents.DYE_USE, SoundSource.BLOCKS);
                itemInHand.consume(1, player);
                return ItemInteractionResult.SUCCESS;
            }
        }

        // 荧光墨囊
        if (itemInHand.getItem() instanceof GlowInkSacItem) {
            if (!textBlock.isGlowing()) {
                textBlock.setGlowing(true);
                textBlock.refresh();
                level.playSound(null, pos, SoundEvents.GLOW_INK_SAC_USE, SoundSource.BLOCKS);
                itemInHand.consume(1, player);
                return ItemInteractionResult.SUCCESS;
            }
        }

        // 普通墨囊
        if (itemInHand.getItem() instanceof InkSacItem) {
            if (textBlock.isGlowing()) {
                textBlock.setGlowing(false);
                textBlock.refresh();
                level.playSound(null, pos, SoundEvents.INK_SAC_USE, SoundSource.BLOCKS);
                itemInHand.consume(1, player);
                return ItemInteractionResult.SUCCESS;
            }
        }

        // 打蜡
        if (itemInHand.getItem() instanceof HoneycombItem) {
            textBlock.setWaxed(true);
            textBlock.refresh();
            if (level instanceof ServerLevel serverLevel) {
                serverLevel.sendParticles(ParticleTypes.WAX_ON,
                        pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5,
                        10, 0.5, 0.2, 0.5, 0.1
                );
                serverLevel.playSound(null, pos, SoundEvents.HONEYCOMB_WAX_ON,
                        SoundSource.BLOCKS, 1.0F, 1.0F
                );
            }
            itemInHand.consume(1, player);
            return ItemInteractionResult.SUCCESS;
        }

        if (player instanceof ServerPlayer serverPlayer
                && ServerPlayNetworking.canSend(serverPlayer, TextOpenS2CMessage.TYPE)) {
            UUID session = UUID.randomUUID();
            textBlock.setPlayerWhoMayEdit(player.getUUID());
            textBlock.editSession = session;
            textBlock.editExpiresAt = level.getGameTime() + EDIT_TIMEOUT_TICKS;
            ServerPlayNetworking.send(serverPlayer, new TextOpenS2CMessage(
                    pos, session, textBlock.getText(), textBlock.getTextAlignment()));
        }
        return ItemInteractionResult.SUCCESS;
    }

    /**
     * 当前这个写字板允许的最大文本长度（字符数）
     *
     * @return 最大文本长度
     */
    public abstract int getMaxTextLength();

    @Override
    public void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.text = tag.getString("text");
        this.color = DyeColor.byId(tag.getInt("color"));
        this.textAlignment = TextAlignment.byId(tag.getInt("text_alignment"));
        this.isWaxed = tag.getBoolean("is_waxed");
        this.isGlowing = tag.getBoolean("is_glowing");
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putString("text", this.text);
        tag.putInt("color", this.color.getId());
        tag.putInt("text_alignment", this.textAlignment.getId());
        tag.putBoolean("is_waxed", this.isWaxed);
        tag.putBoolean("is_glowing", this.isGlowing);
    }

    public boolean playerIsTooFarAwayToEdit(UUID id) {
        if (this.level == null) {
            return true;
        }
        Player player = this.level.getPlayerByUUID(id);
        if (player == null || !player.isAlive() || player.isRemoved()) {
            return true;
        }
        BlockPos pos = this.getBlockPos();
        return player.distanceToSqr(pos.getX(), pos.getY(), pos.getZ()) > 8 * 8;
    }

    @Nullable
    public UUID getPlayerWhoMayEdit() {
        return playerWhoMayEdit;
    }

    public void setPlayerWhoMayEdit(@Nullable UUID playerWhoMayEdit) {
        this.playerWhoMayEdit = playerWhoMayEdit;
        if (playerWhoMayEdit == null) {
            editSession = null;
        }
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public DyeColor getColor() {
        return color;
    }

    public void setColor(DyeColor color) {
        this.color = color;
    }

    public TextAlignment getTextAlignment() {
        return textAlignment;
    }

    public void setTextAlignment(TextAlignment textAlignment) {
        this.textAlignment = textAlignment;
    }

    public boolean isWaxed() {
        return isWaxed;
    }

    public void setWaxed(boolean waxed) {
        isWaxed = waxed;
    }

    public boolean isGlowing() {
        return isGlowing;
    }

    public void setGlowing(boolean glowing) {
        isGlowing = glowing;
    }
}
