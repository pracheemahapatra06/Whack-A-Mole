import java.io.*;
import java.util.ArrayList;
import java.util.List;
public class HighScoreManager {
    private static final String SCORE_FILE = "scores.dat";

    public void saveScores(List<PlayerScore> scores) throws HighScoreException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SCORE_FILE))) {
            oos.writeObject(scores);
        }
        catch (IOException e) {
            throw new HighScoreException("Failed to save high scores", e);
        }
    }

    @SuppressWarnings("unchecked")
    public List<PlayerScore> loadScores() throws HighScoreException {
        File file = new File(SCORE_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(SCORE_FILE))) {
            return (List<PlayerScore>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new HighScoreException("Failed to load high scores", e);
        }
    }

    public void addScore(PlayerScore newScore, List<PlayerScore> scores) {
        scores.add(newScore);
        scores.sort((a, b) -> Integer.compare(b.getScore(), a.getScore()));

        if (scores.size() > 10) {
            scores.subList(10, scores.size()).clear();
        }
    }
}