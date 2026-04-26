package presentation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HomePanel extends JPanel {

    public HomePanel(GameFrame frame) {
        this.setBackground(Color.BLACK);
        this.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 0, 15, 0);
        gbc.gridx = 0;

        JLabel title = new JLabel("SNAKE GAME");
        title.setFont(new Font("Arial", Font.BOLD, 50));
        title.setForeground(Color.GREEN);
        gbc.gridy = 0;
        this.add(title, gbc);

        JButton playButton = new JButton("PLAY");
        playButton.addActionListener(e -> frame.showGame());
        gbc.gridy = 1;
        this.add(playButton, gbc);

        JButton leaderboardButton = new JButton("LEADERBOARD");
        leaderboardButton.addActionListener(e -> new ScorePresentation());
        gbc.gridy = 2;
        this.add(leaderboardButton, gbc);
    }
}