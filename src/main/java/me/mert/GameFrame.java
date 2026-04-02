package me.mert;

import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;

import java.awt.HeadlessException;
import javax.swing.JFrame;

public class GameFrame extends JFrame {
    public GameFrame() throws HeadlessException {
        this.add(new GamePanel());
        this.setTitle("Game");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setUndecorated(true);
        this.pack();
        this.setLocationRelativeTo(null);

        GraphicsDevice gd = GraphicsEnvironment.getLocalGraphicsEnvironment()
                .getDefaultScreenDevice();
        gd.setFullScreenWindow(this);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        this.setVisible(true);
    }
}