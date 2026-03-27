import java.util.*;

public class Building {

    private ArrayList<Block> blocks = new ArrayList<>();

    private double tilt = 0;
    private double velocity = 0;

    public void add(Block b){
        blocks.add(b);
    }

    public Block getTop(){
        if(blocks.size()==0) return null;
        return blocks.get(blocks.size()-1);
    }

    public ArrayList<Block> getAll(){
        return blocks;
    }

    public int size(){
        return blocks.size();
    }

    public void applyForce(double f){
        velocity += f;
    }

    public void update(){
        tilt += velocity;

        velocity *= 0.9;
        tilt *= 0.98;
    }

    public double getTilt(){
        return tilt;
    }

    public boolean isFalling(){
        return Math.abs(tilt) > 25;
    }
}