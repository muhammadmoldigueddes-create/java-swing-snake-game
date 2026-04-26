package metierentity;
import java.util.ArrayList;
public class Snake{
    int x;
    int y;
    int size;
    String direction;
    ArrayList<int[]> body;

    public Snake() {
        this.x = 0;
        this.y = 0;
        this.size = 1;
        this.direction = "RIGHT";
        this.body = new ArrayList<>();
    }
    
    public Snake(int x, int y, int size, String direction) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.direction = direction;
        this.body = new ArrayList<>();
    }
    public int getX() {
        return x;
    }
    public void setX(int x) {
        this.x = x;
    }
    public int getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }
    public int getSize() {
        return size;
    }
    public void setSize(int size) {
        this.size = size;
    }
    public String getDirection() {
        return direction;
    }
    public void setDirection(String direction) {
        this.direction = direction;
    }
    public ArrayList<int[]> getBody() {
        return body;
    }
    public void set(ArrayList<int[]> body) {
        this.body = body;
    }

}