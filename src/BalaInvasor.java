import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.Image;
import javax.swing.ImageIcon;

public class BalaInvasor {
    private int x, y;
    private int velocidad;
    private boolean visible;
    private Image imagenBalaInvasor;

    public BalaInvasor(int x, int y) {
        this.x = x;
        this.y = y;
        this.velocidad = 5;
        this.visible = true;

        try {
            ImageIcon ii = new ImageIcon(getClass().getResource("/imagenes/bola2.png"));
            imagenBalaInvasor = ii.getImage();
        } catch (Exception e) {
            imagenBalaInvasor = null;
        }
    }

    public void mover() {
        y += velocidad;
        if (y > 1080) {
            visible = false;
        }
    }

    public void dibujar(Graphics g) {
        if (visible) {
            if (imagenBalaInvasor != null) {
                g.drawImage(imagenBalaInvasor, x, y, 25, 25, null);
            } else {
                g.setColor(Color.RED);
                g.fillRect(x, y, 25, 25);
            }
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, 25, 25);
    }

	public boolean esVisible() {
		
		return visible;
	}

   
}