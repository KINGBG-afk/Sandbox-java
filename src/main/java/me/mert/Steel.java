package me.mert;

import java.awt.Color;

public class Steel extends Particle {

    public Steel(int i, int j) {
        super(i, j, 0, Color.GRAY);
    }

    @Override
    public boolean update(Particle[][] particleArray) {
        return false;
    }

}
