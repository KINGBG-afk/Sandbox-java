package me.mert.particle;

import java.awt.Color;
import java.util.Random;

public abstract class Particle {
    protected int i, j;
    protected int weight;
    protected Color color;
    protected Random random;

    public Particle(int i, int j, int weight, Color color) {
        this.i = i;
        this.j = j;
        this.weight = weight;
        this.color = color;
        random = new Random();
    }

    public int getI() {
        return this.i;
    }

    public int getJ() {
        return this.j;
    }

    public Color getColor() {
        return this.color;
    }

    // for some reason now if you return true the particles disapear
    public boolean weightUpdate(Particle[][] particleArray) {
        if (this.i + 1 < particleArray.length && particleArray[this.i + 1][this.j] != null
                && particleArray[this.i + 1][this.j].weight < this.weight) {
            swap(particleArray, this.i+1, j);
        }
        return false;
    }

    private void swap(Particle[][] arr, int newI, int newJ) {
        Particle tmp = arr[newI][newJ];
        arr[newI][newJ] = this;
        arr[this.i][this.j] = tmp;

        int tmpI = tmp.i;
        tmp.i = this.i;
        this.i = tmpI;

        int tmpJ = tmp.j;
        tmp.j = this.j;
        this.j = tmpJ;
    }

    public abstract boolean update(Particle[][] particleArray);
}
