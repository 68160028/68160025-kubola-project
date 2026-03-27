import javax.sound.sampled.*;
import java.net.URL;

public class SoundManager {

    public void play(String file, boolean loop){
        try{
            URL url = getClass().getResource("/resources/" + file);

            if(url == null){
                System.out.println("❌ ไม่เจอไฟล์: " + file);
                return;
            }

            AudioInputStream audio = AudioSystem.getAudioInputStream(url);
            Clip clip = AudioSystem.getClip();
            clip.open(audio);

            if(loop){
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            }else{
                clip.start();
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public void play(String file){
        play(file,false);
    }
}