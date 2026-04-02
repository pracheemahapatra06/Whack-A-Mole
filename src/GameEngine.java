import java.util.Random;
import javax.swing.SwingUtilities;

public class GameEngine implements Runnable {
    private static final int GAME_DURATION = 30;
    private static final int GRID_SIZE = 9;
    private static final int SPAWN_INTERVAL = 1000;
    private static final int OCCUPANT_DURATION = 2;

    private final WhackAMoleGame game;
    private final HoleOccupant[] grid;
    private int score;
    private int timeRemaining;
    private boolean gameIsRunning;
    private Random random;

    public GameEngine(WhackAMoleGame game) {
        this.game = game;
        this.grid = new HoleOccupant[GRID_SIZE];
        this.score = 0;
        this.timeRemaining = GAME_DURATION;
        this.gameIsRunning = false;
        this.random = new Random();

        for (int i = 0; i < GRID_SIZE; i++) {
            grid[i] = new EmptyHole();
        }
    }

    @Override
    public void run() {
        gameIsRunning = true;

        try {
            while (gameIsRunning && timeRemaining > 0) {
                timeRemaining--;

                for (HoleOccupant occupant : grid) {
                    occupant.tick();
                }

                spawnOccupant();
                updateUI();

                Thread.sleep(SPAWN_INTERVAL);
            }

            gameIsRunning = false;
            gameOver();

        } catch (InterruptedException e) {
            System.out.println("GameEngine thread interrupted - shutting down gracefully");
            gameIsRunning = false;
        }
    }

    private void spawnOccupant() {
        int emptyCount = 0;
        for (HoleOccupant occupant : grid) {
            if (!occupant.isVisible()) {
                emptyCount++;
            }
        }

        if (emptyCount == 0) {
            return;
        }

        int targetHole = random.nextInt(GRID_SIZE);
        int attempts = 0;
        while (grid[targetHole].isVisible() && attempts < GRID_SIZE) {
            targetHole = (targetHole + 1) % GRID_SIZE;
            attempts++;
        }

        if (attempts >= GRID_SIZE) {
            return;
        }

        if (grid[targetHole].isVisible()) {
            throw new InvalidGameStateException("Attempted to spawn in occupied hole " + targetHole);
        }

        int roll = random.nextInt(100);
        HoleOccupant newOccupant;

        if (roll < 70) {
            newOccupant = new Mole();
        } else if (roll < 90) {
            newOccupant = new Bomb();
        } else {
            newOccupant = new BonusMole();
        }

        newOccupant.show(OCCUPANT_DURATION);
        grid[targetHole] = newOccupant;
    }

    public void handleHoleClick(int holeIndex) {
        if (holeIndex < 0 || holeIndex >= GRID_SIZE) {
            throw new InvalidGameStateException("Invalid hole index: " + holeIndex);
        }

        HoleOccupant occupant = grid[holeIndex];
        if (occupant.isVisible()) {
            int scoreChange = occupant.whack();
            score += scoreChange;
            grid[holeIndex] = new EmptyHole();
        }
    }

    private void updateUI() {
        SwingUtilities.invokeLater(() -> {
            game.updateScore(score);
            game.updateTimer(timeRemaining);
            game.updateGrid(grid);
        });
    }

    private void gameOver() {
        SwingUtilities.invokeLater(() -> {
            game.showGameOver(score);
        });
    }

    public void stop() {
        gameIsRunning = false;
    }

    public HoleOccupant getOccupant(int index) {
        return grid[index];
    }
}