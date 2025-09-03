import javax.sound.sampled.*;
import java.io.IOException;
import java.net.URL;

public class ReproductorDeSonido {

    public void reproducir(String rutaArchivo) {
        try {
            URL url = getClass().getResource(rutaArchivo);
            if (url == null) {
                return;
            }

            AudioInputStream audioStream = AudioSystem.getAudioInputStream(url);
            Clip audioClip = AudioSystem.getClip();
            audioClip.open(audioStream);

            audioClip.start();

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }
}