import java.awt.*;

public class FallingPiece {

    int x,y,w,h;
    int speed=6;

    public FallingPiece(int x,int y,int w,int h){
        this.x=x; this.y=y; this.w=w; this.h=h;
    }

    public void update(){ y+=speed; }

    public void draw(Graphics g,int camY){
        g.setColor(Color.GRAY);
        g.fillRect(x,y-camY,w,h);
    }
}