package me.mert.particle;

import java.awt.Color;
import java.util.Random;

public class Smoke extends Particle {

    private int life;
    private static final Random frandom = new Random();

    public Smoke(int i, int j) {
        super(i, j, -2, new Color(190, 190, 190));
        this.life = random.nextInt(120) + 120;
    }

    @Override
    public boolean update(Particle[][] particleArray) {
        life--;

        if (life <= 0) {
            this.i = -1; // destroying itself
            return true;
        }

        boolean canMoveUp = this.i > 0;
        int dir = frandom.nextBoolean() ? 1 : -1;

        if (canMoveUp && this.j + dir >= 0 && this.j + dir < particleArray[0].length &&
                particleArray[this.i - 1][this.j + dir] == null) {
            this.i--;
            this.j += dir;
            return true;
        }

        if (this.j + dir >= 0 && this.j + dir < particleArray[0].length &&
                particleArray[this.i][this.j + dir] == null) {
            this.j += dir;
            return true;
        }

        return weightUpdate(particleArray);
    }

}
