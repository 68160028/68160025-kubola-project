import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GamePanel extends JPanel implements ActionListener, KeyListener {

    Timer timer;

    Block current;
    Building building = new Building();

    SoundManager sound = new SoundManager();

    GameState state = GameState.PLAYING;

    Image bg;

    boolean isDropping = false;

    final int W = 120;
    final int H = 50;
    final int GROUND_Y = 500;

    int score = 0;

    double worldOffsetY = 0;

    public GamePanel(){

        setPreferredSize(new Dimension(400,600));

        setFocusable(true);
        addKeyListener(this);

        // 🔥 FIX สำคัญ: บังคับให้ panel รับ key
        SwingUtilities.invokeLater(() -> requestFocusInWindow());

        bg = new ImageIcon(getClass().getResource("/resources/backgroundtower.png")).getImage();

        sound.play("bgm.wav", true);

        current = new Block(150,50,W,H);

        timer = new Timer(16,this);
        timer.start();
    }

    public void actionPerformed(ActionEvent e){

        if(state == GameState.PLAYING){

            current.update();

            if(isDropping){

                int targetY = GROUND_Y - building.size()*H;

                if(current.getY() >= targetY){

                    current.setY(targetY);
                    current.stopFalling();

                    Block prev = building.getTop();

                    if(prev != null){

                        int left = Math.max(current.getX(), prev.getX());
                        int right = Math.min(
                                current.getX() + current.getWidth(),
                                prev.getX() + prev.getWidth()
                        );

                        int overlap = right - left;

                        if(overlap <= 0){
                            state = GameState.GAME_OVER;
                            sound.play("fail.wav");
                            return;
                        }

                        double ratio = (double) overlap / current.getWidth();
                        double centerDiff = current.getX() - prev.getX();

                        building.applyForce(centerDiff * (1 - ratio) * 0.06);
                    }

                    building.add(current);

                    score++;

                    current = new Block(150,50,W,H);

                    isDropping = false;
                }
            }

            building.update();

            if(building.isFalling()){
                state = GameState.GAME_OVER;
                sound.play("fail.wav");
            }

            double targetOffset = building.size() * H - 300;
            if(targetOffset < 0) targetOffset = 0;

            worldOffsetY += (targetOffset - worldOffsetY) * 0.08;
        }

        repaint();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        int offset = (int) worldOffsetY;

        g2.drawImage(bg, 0, 0, getWidth(), getHeight(), null);

        Graphics2D gWorld = (Graphics2D) g2.create();

        gWorld.translate(0, offset);

        gWorld.rotate(Math.toRadians(building.getTilt()), getWidth()/2, GROUND_Y + offset);

        for (Block b : building.getAll()) {
            b.draw(gWorld, 0);
        }

        gWorld.dispose();

        current.draw(g2, 0);

        g.setColor(Color.BLACK);
        g.drawString("Score: " + score, 10, 20);

        if (state == GameState.GAME_OVER) {

            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("GAME OVER", 120, 280);

            g.setFont(new Font("Arial", Font.PLAIN, 16));
            g.drawString("Press SPACE to Restart", 105, 320);
        }
    }

    public void keyPressed(KeyEvent e){

        // 🔍 debug (ลบได้ทีหลัง)
        System.out.println("KEY: " + e.getKeyCode());

        if(e.getKeyCode()==KeyEvent.VK_SPACE){

            if(state == GameState.GAME_OVER){

                building = new Building();

                score = 0;
                state = GameState.PLAYING;

                sound.play("bgm.wav", true);

                current = new Block(150,50,W,H);

                isDropping = false;
                worldOffsetY = 0;

                return;
            }

            if(!isDropping){
                current.drop();   // ✅ ใช้ได้แล้ว
                isDropping = true;
            }
        }
    }

    public void keyReleased(KeyEvent e){}
    public void keyTyped(KeyEvent e){}
}