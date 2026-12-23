package com.github.ysbbbbbb.kaleidoscopetavern.init;

import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public final class ModParticles {

    public static final SimpleParticleType WATER_TAP_DRIP = FabricParticleTypes.simple(true);
    public static final SimpleParticleType LAVA_TAP_DRIP = FabricParticleTypes.simple(true);

    // 小型香薰粒子
    public static final SimpleParticleType SAKURA_INCENSE_PARTICLE = FabricParticleTypes.simple(false);
    public static final SimpleParticleType PINE_INCENSE_PARTICLE = FabricParticleTypes.simple(false);
    public static final SimpleParticleType GINKGO_INCENSE_PARTICLE = FabricParticleTypes.simple(false);
    public static final SimpleParticleType SPORE_INCENSE_PARTICLE = FabricParticleTypes.simple(false);
    public static final SimpleParticleType CATNIP_INCENSE_PARTICLE = FabricParticleTypes.simple(false);
    public static final SimpleParticleType SNOW_INCENSE_PARTICLE = FabricParticleTypes.simple(false);
    public static final SimpleParticleType BUTTERFLY_INCENSE_PARTICLE = FabricParticleTypes.simple(false);
    public static final SimpleParticleType FIREFLY_INCENSE_PARTICLE = FabricParticleTypes.simple(false);

    // 大型香薰粒子
    public static final SimpleParticleType PINE_INCENSE_LARGE_PARTICLE = FabricParticleTypes.simple(false);
    public static final SimpleParticleType GINKGO_INCENSE_LARGE_PARTICLE = FabricParticleTypes.simple(false);
    public static final SimpleParticleType CATNIP_INCENSE_LARGE_PARTICLE = FabricParticleTypes.simple(false);
    public static final SimpleParticleType SNOW_INCENSE_LARGE_PARTICLE = FabricParticleTypes.simple(false);
    public static final SimpleParticleType BUTTERFLY_INCENSE_LARGE_PARTICLE = FabricParticleTypes.simple(false);
    public static final SimpleParticleType FIREFLY_INCENSE_LARGE_PARTICLE = FabricParticleTypes.simple(false);

    public static void registerParticles() {
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "water_tap_drip"), WATER_TAP_DRIP);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "lava_tap_drip"), LAVA_TAP_DRIP);
        registerIncense("sakura_incense", SAKURA_INCENSE_PARTICLE);
        registerIncense("pine_incense", PINE_INCENSE_PARTICLE);
        registerIncense("ginkgo_incense", GINKGO_INCENSE_PARTICLE);
        registerIncense("spore_incense", SPORE_INCENSE_PARTICLE);
        registerIncense("catnip_incense", CATNIP_INCENSE_PARTICLE);
        registerIncense("snow_incense", SNOW_INCENSE_PARTICLE);
        registerIncense("butterfly_incense", BUTTERFLY_INCENSE_PARTICLE);
        registerIncense("firefly_incense", FIREFLY_INCENSE_PARTICLE);
        registerIncense("pine_incense_large", PINE_INCENSE_LARGE_PARTICLE);
        registerIncense("ginkgo_incense_large", GINKGO_INCENSE_LARGE_PARTICLE);
        registerIncense("catnip_incense_large", CATNIP_INCENSE_LARGE_PARTICLE);
        registerIncense("snow_incense_large", SNOW_INCENSE_LARGE_PARTICLE);
        registerIncense("butterfly_incense_large", BUTTERFLY_INCENSE_LARGE_PARTICLE);
        registerIncense("firefly_incense_large", FIREFLY_INCENSE_LARGE_PARTICLE);
    }

    private static void registerIncense(String name, SimpleParticleType particle) {
        Identifier id = Identifier.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, name);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, id, particle);
        BuiltInRegistries.PARTICLE_TYPE.addAlias(id.withSuffix("_particle"), id);
    }
}
