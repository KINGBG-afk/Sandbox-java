package me.mert.enums;

import me.mert.particle.Particle;
import me.mert.particle.Sand;
import me.mert.particle.Steel;
import me.mert.particle.Water;
import me.mert.particle.Fire;

public enum ParticleType {
    SAND,
    WATER,
    FIRE,
    STEEL;

    public Particle createParticle(int i, int j) {
        return switch (this) {
            case SAND  -> new Sand(i, j);
            case WATER -> new Water(i, j);
            case STEEL -> new Steel(i, j);
            case FIRE  -> new Fire(i, j);
        };
    }
}