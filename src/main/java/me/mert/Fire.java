package me.mert;

import java.awt.Color;
import java.util.Random;

public class Fire extends Particle {
    private int life;
    private static final Random frandom = new Random();

    Fire(int i, int j) {
        // cannot referance random so we make another random
        super(i, j, -1, new Color(255, 100 + frandom.nextInt(100), 0));

        this.life = random.nextInt(30) + 30;
    }

    @Override
    public boolean update(Particle[][] particleArray) {
        life--;

        if (life <= 0) {
            this.i = -1; // destroying itself
            return true;
        }
        /*
         * if (this.i > 0 && particleArray[this.i -1][this.j] == null) {
         * this.i--;
         * return true;
         * }
         */

        int dir = frandom.nextBoolean() ? 1 : -1;

        if (this.i > 0 && this.j + dir >= 0 && this.j + dir < particleArray[0].length &&
                particleArray[this.i - 1][this.j + dir] == null) {
            this.i--;
            this.j += dir;
            return true;
        }

        return false;
    }

}
