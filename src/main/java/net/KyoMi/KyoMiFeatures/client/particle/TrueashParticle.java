package net.KyoMi.KyoMiFeatures.client.particle;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.core.particles.SimpleParticleType;

public class TrueashParticle extends TextureSheetParticle {

    // Удобный статический метод для регистрации
    public static TrueashParticleProvider provider(SpriteSet spriteSet) {
        return new TrueashParticleProvider(spriteSet);
    }

    public static class TrueashParticleProvider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;

        public TrueashParticleProvider(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        @Override
        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            return new TrueashParticle(worldIn, x, y, z, xSpeed, ySpeed, zSpeed, this.spriteSet);
        }
    }

    private final SpriteSet spriteSet;

    protected TrueashParticle(ClientLevel world, double x, double y, double z, double vx, double vy, double vz, SpriteSet spriteSet) {
        super(world, x, y, z);
        this.spriteSet = spriteSet;

        // Свойства из твоего кода MCreator
        this.setSize(0.2f, 0.2f);
        this.quadSize *= 2f;
        this.lifetime = 100;
        this.gravity = 0.065f;
        this.hasPhysics = false;

        // Передаем скорость
        this.xd = vx;
        this.yd = vy;
        this.zd = vz;

        // Выбираем текстуру
        this.pickSprite(spriteSet);
    }

    @Override
    public ParticleRenderType getRenderType() {
        // Полупрозрачный тип рендера (как в твоем коде)
        return ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    @Override
    public void tick() {
        super.tick();
        // Если текстура анимированная (несколько кадров), раскомментируй строку ниже:
        // this.setSpriteFromAge(this.spriteSet);
    }
}