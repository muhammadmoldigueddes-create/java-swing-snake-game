package presentation;

import javax.swing.*;

public class GameFrame extends JFrame {

    public GameFrame() {
        this.setTitle("Snake Game");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        showHome();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    public void showHome() {
        this.getContentPane().removeAll();
        this.add(new HomePanel(this));
        this.pack();
        this.revalidate();
        this.repaint();
    }

    public void showGame() {
    this.getContentPane().removeAll();
    this.add(new GamePanel(this));
    this.pack();
    this.revalidate();
    this.repaint();
}
}