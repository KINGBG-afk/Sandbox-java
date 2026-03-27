package me.mert.particle;

import java.awt.Color;

public class Sand extends Particle {

    public Sand(int i, int j) {
        super(i, j, 6, new Color(255, 208, 144));
    }

    @Override
    public boolean update(Particle[][] particleArray) {
        if (this.i >= particleArray.length - 1) {
            return false;
        }

        int dir = random.nextBoolean() ? 1 : -1;

        if (particleArray[this.i + 1][this.j] == null) {
            this.i++;
            return true;
        }

        else if (0 <= this.j + dir && this.j + dir < particleArray[0].length &&
                particleArray[this.i][this.j + dir] == null &&
                particleArray[this.i + 1][this.j + dir] == null) {
            this.i++;
            this.j += dir;
            return true;
        }

        return weightUpdate(particleArray);
    }

}
