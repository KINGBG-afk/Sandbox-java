package me.mert.particle;

import java.awt.Color;

public class Steel extends Particle {

    public Steel(int i, int j) {
        super(i, j, 99, Color.GRAY);
    }

    @Override
    public boolean update(Particle[][] particleArray) {
        return false;
    }

}
