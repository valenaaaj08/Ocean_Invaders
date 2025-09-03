import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.Image;
import javax.swing.ImageIcon;

public class Bala {
    private int x, y;
    private int velocidad;
    private boolean visible;
    private Image imagenBala;

    public Bala(int x, int y) {
        this.x = x;
        this.y = y;
        this.velocidad = 15;
        this.visible = true;
        
        try {
            ImageIcon ii = new ImageIcon(getClass().getResource("/imagenes/bola.png"));
            imagenBala = ii.getImage();
        } catch (Exception e) {
            imagenBala = null;
        }
    }

    public void mover() {
        y -= velocidad;
        if (y < 0) {
            visible = false;
        }
    }

    public void dibujar(Graphics g) {
        if (visible) {
            if (imagenBala != null) {
                g.drawImage(imagenBala, x, y, 25, 25, null);
            } else {
                g.setColor(Color.YELLOW);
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

