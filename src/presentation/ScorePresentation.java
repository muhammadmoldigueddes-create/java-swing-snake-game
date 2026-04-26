package presentation;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import dao.SnakeDaolmp;
import metierentity.Score;

public class ScorePresentation extends JFrame {

    private SnakeDaolmp dao = new SnakeDaolmp();
    private JTable table;
    private DefaultTableModel tableModel;

    public ScorePresentation() {
        this.setTitle("Leaderboard");
        this.setSize(400, 500);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

       
        String[] columns = {"ID", "Player Name", "Points"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

       
        loadScores();

        
        JButton backButton = new JButton("Back to Game");
        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        this.add(new JScrollPane(table), BorderLayout.CENTER);
        this.add(backButton, BorderLayout.SOUTH);
        this.setVisible(true);
    }

    public void loadScores() {
        tableModel.setRowCount(0);
        List<Score> scores = dao.getallscores();
        for (Score s : scores) {
            tableModel.addRow(new Object[]{s.getId(), s.getPlayerName(), s.getPoints()});
        }
    }
}