package me.mert.particle;

import java.awt.Color;

public class Water extends Particle {

    int direction;

    public Water(int i, int j) {
        super(i, j, 5, new Color(0, 101, 196));
        direction = random.nextBoolean() ? 1 : -1;
    }

    @Override
    public boolean update(Particle[][] particleArray) {
        int dir = random.nextBoolean() ? 1 : -1;
        boolean isPosibleToMoveDown = (this.i + 1 < particleArray.length);

        if (isPosibleToMoveDown &&
                particleArray[this.i + 1][this.j] == null) {
            this.i++;
            return true;
        }

        else if (0 <= this.j + dir && this.j + dir < particleArray[0].length &&
                isPosibleToMoveDown &&
                particleArray[this.i][this.j + dir] == null &&
                particleArray[this.i + 1][this.j + dir] == null) {
            this.i++;
            this.j += dir;
            return true;
        }

        else if (0 <= this.j + direction && this.j + direction < particleArray[0].length &&
                particleArray[this.i][this.j + direction] == null) {

            if (0 <= this.j + direction + direction && this.j + direction + direction < particleArray[0].length &&
                    particleArray[this.i][this.j + direction + direction] == null) {
                this.j += direction + direction;
                return true;
            }

            this.j += direction;
            return true;
        }

        direction = -direction;
        return weightUpdate(particleArray);
    }

}
