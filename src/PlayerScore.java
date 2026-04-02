import java.io.Serializable;

public class PlayerScore implements Serializable{
    private static final long serialVersionUID=1L;

    private String PNAME;
    private int score;
    private long timestamp;

    public PlayerScore(String PNAME, int score) {
        this.PNAME =PNAME;
        this.score =score;
        this.timestamp = System.currentTimeMillis();
    }

    public String getPNAME(){
        return PNAME;
    }

    public int getScore(){
        return score;
    }

    public long getTimestamp(){
        return timestamp;
    }

    @Override
    public String toString(){
        return PNAME + ": " + score;
    }
}