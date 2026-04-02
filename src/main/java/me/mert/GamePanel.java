package me.mert;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;

import javax.swing.*;

import me.mert.enums.ParticleType;
import me.mert.particle.Fire;
import me.mert.particle.Particle;
import me.mert.particle.Sand;
import me.mert.particle.Smoke;
import me.mert.particle.Steel;
import me.mert.particle.Water;

public class GamePanel extends JPanel
        implements ActionListener, KeyListener, MouseListener, MouseMotionListener, MouseWheelListener {

    static final int ROWS = 250;
    static final int COLS = 430;
    static final int CELL_SIZE = 4;

    static final int ARRAY_PIXEL_WIDTH = COLS * CELL_SIZE;
    static final int ARRAY_PIXEL_HEIGHT = ROWS * CELL_SIZE;

    Particle[][] particleArray = new Particle[ROWS][COLS];
    ArrayList<Particle> activeParticles = new ArrayList<>();

    ParticleType selectedOption;
    int[] pointerPos;

    boolean running;
    Timer timer;

    // RADIUS of pointer circle
    int brushSize;

    public GamePanel() {
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.setLayout(null);

        SwingUtilities.invokeLater(() -> {
            // event listeners
            this.addKeyListener(this);
            this.addMouseListener(this);
            this.addMouseMotionListener(this);
            this.addMouseWheelListener(this);

            // buttons
            placeButton(0, "SAND", ParticleType.SAND, new Color(255, 208, 144), Color.BLACK);
            placeButton(1, "WATER", ParticleType.WATER, new Color(0, 101, 196), Color.BLACK);
            placeButton(2, "STEEL", ParticleType.STEEL, Color.GRAY, Color.BLACK);
            placeButton(3, "SMOKE", ParticleType.SMOKE, Color.GRAY, Color.BLACK);
            placeButton(4, "FIRE", ParticleType.FIRE, Color.RED, Color.BLACK);
        });

        // defaults
        pointerPos = new int[] { 0, 0 };
        brushSize = 5;
        selectedOption = ParticleType.SAND;

        running = true;
        timer = new Timer(9, this);
        timer.start();
    }

    public final void placeButton(int place, String text, ParticleType option, Color backgroundColor,
            Color ForegroundColor) {
        JButton button = new JButton();
        button.setText(text);
        button.setBackground(backgroundColor);
        button.setForeground(ForegroundColor);
        button.setBounds(20 + (160 * place), ARRAY_PIXEL_HEIGHT + 5, 140, 30);
        button.setFocusable(false);

        // change selectedOption when button pressed
        button.addActionListener(e -> {
            selectedOption = option;
        });

        this.add(button);
    }

    public int[] getCellIndex(int mx, int my) {
        if (0 <= mx && mx < ARRAY_PIXEL_WIDTH && my <= my && my < ARRAY_PIXEL_HEIGHT) {
            int row = my / CELL_SIZE;
            int col = mx / CELL_SIZE;
            return new int[] { row, col };
        }
        return new int[] { -1, -1 };
    }

    public void placeSelectedParticle(ParticleType option, int row, int col) {
        switch (option) {
            case SAND -> particleArray[row][col] = new Sand(row, col);
            case WATER -> particleArray[row][col] = new Water(row, col);
            case STEEL -> particleArray[row][col] = new Steel(row, col);
            case FIRE -> particleArray[row][col] = new Fire(row, col);
            case SMOKE -> particleArray[row][col] = new Smoke(row, col);
        }
    }

    public void placeParticles(int centerX, int centerY, int radius, boolean delete) {
        for (int row = centerY - radius; row < centerY + radius; row++) {
            for (int col = centerX - radius; col < centerX + radius; col++) {
                double dist = Math.sqrt((centerX - col) * (centerX - col) + (centerY - row) * (centerY - row));

                if (row >= 0 && row < ROWS && col >= 0 && col < COLS && dist <= radius) {
                    if (!delete) {

                        if (particleArray[row][col] == null) {
                            placeSelectedParticle(selectedOption, row, col);
                            activeParticles.add(particleArray[row][col]);
                        }
                    } else if (particleArray[row][col] != null) {
                        activeParticles.remove(particleArray[row][col]);
                        particleArray[row][col] = null;
                    }
                }
            }
        }
    }

    public void updateParticles() {
        Iterator<Particle> iterator = activeParticles.iterator();

        while (iterator.hasNext()) {
            Particle particle = iterator.next();
            int oldI = particle.getI();
            int oldJ = particle.getJ();

            if (particle.update(particleArray)) {
                particleArray[oldI][oldJ] = null;

                if (particle.getI() != -1) {
                    particleArray[particle.getI()][particle.getJ()] = particle;
                } else {
                    iterator.remove(); // a whole iterator just for this
                }
            }
        }
    }

    public void draw(Graphics g) {

        for (Particle particle : activeParticles) {
            g.setColor(particle.getColor());
            g.fillRect(particle.getJ() * CELL_SIZE, particle.getI() * CELL_SIZE, CELL_SIZE, CELL_SIZE);
        }

        // pointer
        if (pointerPos[0] != -1) {
            g.setColor(Color.GRAY);
            g.drawOval(
                    (pointerPos[1] * CELL_SIZE) - (CELL_SIZE * brushSize),
                    (pointerPos[0] * CELL_SIZE) - (CELL_SIZE * brushSize),
                    brushSize * 2 * CELL_SIZE,
                    brushSize * 2 * CELL_SIZE);

        }

        g.setColor(Color.WHITE);
        g.drawRect(0, 0, ARRAY_PIXEL_WIDTH, ARRAY_PIXEL_HEIGHT);
    }

    public void mouseAction(MouseEvent e, boolean delete) {
        int[] pos = getCellIndex(e.getX(), e.getY());
        pointerPos = pos;
        if (pos[0] != -1) {
            placeParticles(pos[1], pos[0], brushSize, delete);
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        int button = e.getButton();
        if (button == MouseEvent.BUTTON1) {
            mouseAction(e, false);
        } else if (button == MouseEvent.BUTTON3) {
            mouseAction(e, true);
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        int modifier = e.getModifiersEx();

        if ((modifier & KeyEvent.BUTTON1_DOWN_MASK) != 0) {
            mouseAction(e, false);
        } else if ((modifier & KeyEvent.BUTTON3_DOWN_MASK) != 0) {
            mouseAction(e, true);
        }

    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        int rotation = e.getWheelRotation();

        if (rotation < 0) {
            brushSize++;
        } else {
            brushSize--;
        }

        brushSize = Math.clamp(brushSize, 1, 40);
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        pointerPos = getCellIndex(e.getX(), e.getY());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            repaint();
            updateParticles();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            System.exit(0);
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
    }

    @Override
    public void mouseExited(MouseEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

}