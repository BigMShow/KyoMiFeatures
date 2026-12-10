package net.KyoMi.KyoMiFeatures.particle;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;
import java.util.function.Supplier;

public class ModParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES =
            DeferredRegister.create(BuiltInRegistries.PARTICLE_TYPE, "kyomifeatures");

    // Создаём простой тип частицы.
    // boolean параметр: true, если частица должна скрываться при настройках графики "Минимальные".
    public static final Supplier<SimpleParticleType> TRUE_ASH =
            PARTICLE_TYPES.register("trueash", () -> new SimpleParticleType(false));
}