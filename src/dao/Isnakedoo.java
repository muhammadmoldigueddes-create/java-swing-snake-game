package dao;

import java.util.List;
import metierentity.Score;
public interface Isnakedoo{
    public Score getscore(Score score);
    public List<Score> getallscores();
    public void savescore(Score score);
    public void deletescore(Score score);



}