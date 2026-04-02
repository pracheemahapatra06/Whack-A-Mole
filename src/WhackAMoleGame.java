import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class WhackAMoleGame extends JFrame {
    private static final int GRID_ROWS = 3;
    private static final int GRID_COLS = 6;
    private static final int CELL_SIZE = 120;

    private JLabel scoreLabel;
    private JLabel timerLabel;
    private JLabel[] holeLabels;
    private JPanel gamePanel;
    private JButton startButton;

    private GameEngine gameEngine;
    private Thread gameThread;
    private HighScoreManager scoreManager;
    private List<PlayerScore> highScores;
    private boolean gameStarted;

    public WhackAMoleGame() {
        super("Whack-A-Mole");
        this.scoreManager = new HighScoreManager();
        this.holeLabels = new JLabel[GRID_ROWS * GRID_COLS];
        this.gameStarted = false;

        loadHighScores();
        setupGUI();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                shutdown();
            }
        });

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void setupGUI() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(164, 200, 210));
        //mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel topPanel = createTopPanel();
        mainPanel.add(topPanel, BorderLayout.NORTH);

        gamePanel = createGamePanel();
        mainPanel.add(gamePanel, BorderLayout.CENTER);

        JPanel bottomPanel = createBottomPanel();
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 10));
        panel.setBackground(new Color(46, 62, 77));

        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 24));
        scoreLabel.setForeground(Color.WHITE);

        timerLabel = new JLabel("Time: 30 s");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        timerLabel.setForeground(Color.WHITE);

        panel.add(scoreLabel);
        panel.add(timerLabel);

        return panel;
    }

    private JPanel createGamePanel() {
        JPanel panel = new JPanel(new GridLayout(GRID_ROWS, GRID_COLS, 10, 10));
        panel.setBackground(new Color(164, 200, 210));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        for (int i = 0; i < GRID_ROWS * GRID_COLS; i++) {
            final int index = i;

            JPanel holePanel = new JPanel(new BorderLayout());
            holePanel.setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));
            holePanel.setBackground(new Color(56, 55, 55));

            JLabel label = new JLabel();
            label.setHorizontalAlignment(JLabel.CENTER);
            label.setVerticalAlignment(JLabel.CENTER);
            holeLabels[i] = label;

            holePanel.add(label, BorderLayout.CENTER);

            holePanel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    if (gameEngine != null && gameStarted) {
                        gameEngine.handleHoleClick(index);
                    }
                }

                @Override
                public void mouseEntered(MouseEvent e) {
                    if (gameStarted) {
                        holePanel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                    }
                }
            });

            panel.add(holePanel);
        }

        return panel;
    }

    private JPanel createBottomPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panel.setBackground(new Color(44, 62, 80));

        startButton = new JButton("START GAME");
        startButton.setFont(new Font("Arial", Font.BOLD, 18));
        startButton.setPreferredSize(new Dimension(200, 50));

        startButton.setOpaque(true);
        startButton.setBorderPainted(false);
        startButton.setBackground(new Color(128, 167, 88));
        startButton.setForeground(Color.WHITE);
        startButton.setFocusPainted(false);
        startButton.addActionListener(e -> startNewGame());

        JButton highScoresButton = new JButton("High Scores");
        highScoresButton.setFont(new Font("Arial", Font.BOLD, 16));
        highScoresButton.setPreferredSize(new Dimension(150, 40));
        highScoresButton.addActionListener(e -> showHighScores());

        panel.add(startButton);
        panel.add(highScoresButton);

        return panel;
    }

    private void startNewGame() {
        if (gameThread != null && gameThread.isAlive()) {
            gameEngine.stop();
            gameThread.interrupt();
            try {
                gameThread.join(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        gameStarted = true;
        startButton.setText("RESTART");
        startButton.setBackground(new Color(199, 86, 53));

        gameEngine = new GameEngine(this);
        gameThread = new Thread(gameEngine);
        gameThread.setDaemon(true);
        gameThread.start();
    }

    public void updateScore(int score) {
        scoreLabel.setText("Score: " + score);
    }

    public void updateTimer(int time) {
        timerLabel.setText("Time: " + time);
    }

    public void updateGrid(HoleOccupant[] grid) {
        for (int i = 0; i < grid.length && i < holeLabels.length; i++) {
            HoleOccupant occupant = grid[i];
            if (occupant != null && occupant.isVisible()) {
                holeLabels[i].setIcon(occupant.getImage());
            } else {
                holeLabels[i].setIcon(null);
            }
        }
    }

    public void showGameOver(int finalScore) {
        gameStarted = false;
        startButton.setText("START GAME");
        startButton.setBackground(new Color(46, 204, 113));

        String name = JOptionPane.showInputDialog(
                this,
                "Final Score: " + finalScore + "\nEnter your name:",
                "Game Over!",
                JOptionPane.PLAIN_MESSAGE
        );

        if (name != null && !name.trim().isEmpty()) {
            PlayerScore score = new PlayerScore(name.trim(), finalScore);
            scoreManager.addScore(score, highScores);
            try {
                scoreManager.saveScores(highScores);
            } catch (HighScoreException e) {
                showError("Failed to save high score: " + e.getMessage());
            }
            showHighScores();
        }
    }

    private void showHighScores() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== HIGH SCORES ===\n\n");

        if (highScores.isEmpty()) {
            sb.append("No high scores yet!");
        } else {
            for (int i = 0; i < highScores.size(); i++) {
                PlayerScore score = highScores.get(i);
                sb.append(String.format("%d. %s - %d\n",
                        i + 1, score.getPNAME(), score.getScore()));
            }
        }

        JOptionPane.showMessageDialog(this, sb.toString(), "High Scores", JOptionPane.INFORMATION_MESSAGE);
    }

    private void loadHighScores() {
        try {
            highScores = scoreManager.loadScores();
        } catch (HighScoreException e) {
            showError("Failed to load high scores: " + e.getMessage());
            highScores = new ArrayList<>();
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void shutdown() {
        if (gameThread != null && gameThread.isAlive()) {
            gameEngine.stop();
            gameThread.interrupt();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            }
            catch (Exception e) {}
            new WhackAMoleGame();
        });
    }
}