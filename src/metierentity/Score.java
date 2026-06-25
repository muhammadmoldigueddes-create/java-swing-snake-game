package metierentity;
public class Score {

    private int id;
    private int points;
    private String playerName;
    public Score() {
    }

    public Score(int id, int points, String playerName) {
        this.id = id;
        this.points = points;
        this.playerName = playerName;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getPoints() {
        return points;
    }
    public void setPoints(int points) {
        this.points = points;
    }
    public String getPlayerName() {
        return playerName;
    }
    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

}