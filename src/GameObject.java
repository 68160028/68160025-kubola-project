import java.awt.*;

public abstract class GameObject implements Drawable, Moveable {

    protected int x, y;

    public GameObject(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getX(){ return x; }
    public int getY(){ return y; }
}