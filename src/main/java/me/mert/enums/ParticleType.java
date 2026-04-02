package me.mert.enums;

import me.mert.particle.Particle;
import me.mert.particle.Sand;
import me.mert.particle.Steel;
import me.mert.particle.Water;
import me.mert.particle.Fire;
import me.mert.particle.Smoke;

public enum ParticleType {
    SAND,
    WATER,
    FIRE,
    SMOKE,
    STEEL;

    public Particle createParticle(int i, int j) {
        return switch (this) {
            case SAND -> new Sand(i, j);
            case WATER -> new Water(i, j);
            case STEEL -> new Steel(i, j);
            case FIRE -> new Fire(i, j);
            case SMOKE -> new Smoke(i, j);
        };
    }
}