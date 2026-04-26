package presentation;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import metierentity.*;
import dao.SnakeDaolmp;
import metierentity.Score;

public class GamePanel extends JPanel implements ActionListener {
    
    private Snake snake = new Snake();
    private Food food = new Food();
    private Timer timer;
    private int score = 0;
    private boolean running = false;
    private Random random = new Random();

    private GameFrame frame;

public GamePanel(GameFrame frame) {
    this.frame = frame;
    this.setPreferredSize(new Dimension(600, 600));
    this.setBackground(Color.BLACK);
    this.setFocusable(true);
    setupKeys();
    startgame();
}

    private void setupKeys() {
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("LEFT"), "LEFT");
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("RIGHT"), "RIGHT");
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("UP"), "UP");
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("DOWN"), "DOWN");
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("R"), "RESTART");
getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("H"), "HOME");

getActionMap().put("RESTART", new AbstractAction() {
    public void actionPerformed(ActionEvent e) {
        if (!running) startgame();
    }
});

getActionMap().put("HOME", new AbstractAction() {
    public void actionPerformed(ActionEvent e) {
        if (!running) frame.showHome();
    }
});

        getActionMap().put("LEFT", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                if (!snake.getDirection().equals("RIGHT")) snake.setDirection("LEFT");
            }
        });
        getActionMap().put("RIGHT", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                if (!snake.getDirection().equals("LEFT")) snake.setDirection("RIGHT");
            }
        });
        getActionMap().put("UP", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                if (!snake.getDirection().equals("DOWN")) snake.setDirection("UP");
            }
        });
        getActionMap().put("DOWN", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                if (!snake.getDirection().equals("UP")) snake.setDirection("DOWN");
            }
        });
    }

    public void startgame() {
        running = true;
        score = 0;
        snake.getBody().clear();
        snake.setDirection("RIGHT");
        snake.getBody().add(new int[]{10, 10});
        food.setX(random.nextInt(20));
        food.setY(random.nextInt(20));
        timer = new Timer(500, this);
        timer.start();
    }

    public void move() {
        int[] head = snake.getBody().get(0);
        int newX = head[0];
        int newY = head[1];

        switch (snake.getDirection()) {
            case "UP": newY--; break;
            case "DOWN": newY++; break;
            case "LEFT": newX--; break;
            case "RIGHT": newX++; break;
        }

        int[] newHead = new int[]{newX, newY};
        snake.getBody().add(0, newHead);
    }

    public void checkFood() {
        int[] head = snake.getBody().get(0);
        if (head[0] == food.getX() && head[1] == food.getY()) {
            score++;
            food.setX(random.nextInt(20));
            food.setY(random.nextInt(20));
        } else {
            snake.getBody().remove(snake.getBody().size() - 1);
        }
    }
    public void saveScore() {
    String playerName = JOptionPane.showInputDialog(this, "Game Over! Enter your name:");
    if (playerName != null && !playerName.isEmpty()) {
        SnakeDaolmp dao = new SnakeDaolmp();
        Score s = new Score(0, score, playerName);
        dao.savescore(s);
    }
}

    public void checkcollisions() {
    int[] head = snake.getBody().get(0);
    if (head[0] < 0 || head[0] >= 20 || head[1] < 0 || head[1] >= 20) {
        running = false;
        timer.stop();
        saveScore();
    }
    for (int i = 1; i < snake.getBody().size(); i++) {
        int[] x = snake.getBody().get(i);
        if (head[0] == x[0] && head[1] == x[1]) {
            running = false;
            timer.stop();
            saveScore();
        }
    }
}

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.RED);
        g.fillRect(food.getX() * 30, food.getY() * 30, 30, 30);

        for (int i = 0; i < snake.getBody().size(); i++) {
            if (i == 0) {
                g.setColor(Color.GREEN);
            } else {
                g.setColor(new Color(0, 180, 0));
            }
            g.fillRect(snake.getBody().get(i)[0] * 30, snake.getBody().get(i)[1] * 30, 30, 30);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);

        if (!running) {
    g.setColor(Color.RED);
    g.setFont(new Font("Arial", Font.BOLD, 50));
    g.drawString("GAME OVER", 120, 300);
    g.setFont(new Font("Arial", Font.BOLD, 20));
    g.drawString("Score: " + score, 250, 350);
    g.drawString("Press R to restart", 200, 390);
    g.drawString("Press H for home", 205, 420);
}

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            move();
            checkFood();
            checkcollisions();
        }
        repaint();
    }
    
}