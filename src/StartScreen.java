import javax.swing.*;
import java.awt.*;

public class StartScreen extends JPanel {

    Image bg;
    GameFrame frame;
    SoundManager sound = new SoundManager();

    public StartScreen(GameFrame frame){

        this.frame = frame;

        setPreferredSize(new Dimension(400,600));
        setLayout(null);

        bg = new ImageIcon(getClass().getResource("/resources/menu.png")).getImage();

        JButton start = new JButton("START");
        start.setBounds(130,400,140,50);

        start.addActionListener(e -> {
            sound.play("click.wav");
            frame.startGame();
        });

        add(start);
    }

    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        g.drawImage(bg,0,0,getWidth(),getHeight(),null);
    }
}