package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import metierentity.Score;
public class SnakeDaolmp implements Isnakedoo {
@Override
public Score getscore(Score score) {
    Connection connection = SingletonConnection.getConnection();
    Score s = null;
    try {
        PreparedStatement ps=connection.prepareStatement("select * from scores where id=?");
        ps.setInt(1, score.getId());
        ResultSet rs=ps.executeQuery();
       if(rs.next()) {
            s=new Score(rs.getInt("id"), rs.getInt("points"), rs.getString("playerName"));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return s;
}
@Override
public void savescore(Score score) {
    Connection connection = SingletonConnection.getConnection();
    try {
        PreparedStatement ps=connection.prepareStatement("insert into scores (id, points, playerName) values (?, ?, ?)");
        ps.setInt(1, score.getId());
        ps.setInt(2, score.getPoints());
        ps.setString(3, score.getPlayerName());
        ps.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
@Override
public void deletescore(Score score) {
    Connection connection=SingletonConnection.getConnection();
    try {
        PreparedStatement ps=connection.prepareStatement("delete from scores where id=?");
        ps.setInt(1, score.getId());
        ps.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
@Override
public java.util.List<Score> getallscores() {
    Connection connection=SingletonConnection.getConnection();
    List<Score> scores = new ArrayList<>();
    try {
        PreparedStatement ps=connection.prepareStatement("select * from scores");
        ResultSet rs=ps.executeQuery();
        while(rs.next()) {
            Score s=new Score(rs.getInt("id"), rs.getInt("points"), rs.getString("playerName"));
            scores.add(s);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return scores;
}

}