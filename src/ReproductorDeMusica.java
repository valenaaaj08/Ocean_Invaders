import javax.sound.sampled.*;
import java.io.IOException;
import java.net.URL;

public class ReproductorDeMusica {
    
    public void reproducirMusica(String rutaArchivo) {
        try {
            URL url = getClass().getResource(rutaArchivo);
            if (url == null) {
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(url);
            
            AudioFormat format = audioStream.getFormat();
            DataLine.Info info = new DataLine.Info(Clip.class, format);
            
            Clip audioClip = (Clip) AudioSystem.getLine(info);
            audioClip.open(audioStream);
            
            audioClip.loop(Clip.LOOP_CONTINUOUSLY);
            
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }
}