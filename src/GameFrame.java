import javax.swing.*;

public class GameFrame extends JFrame {

    public GameFrame(){
        setTitle("Tower Bloxx Style");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        setContentPane(new StartScreen(this));

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void startGame(){
        setContentPane(new GamePanel());
        revalidate();
    }

    public static void main(String[] args){
        new GameFrame();
    }
}