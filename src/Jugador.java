import java.awt.*;
import javax.swing.ImageIcon;
import javax.swing.JPanel;


public class Jugador extends JPanel {
    private int naveX, naveY;
    private int naveAncho, naveAlto;
    private int naveVelocidad;
    private boolean naveViva = true;
    private Image imagen;
    private ReproductorDeSonido sonidoDisparo = new ReproductorDeSonido();
    
    public Jugador(int naveX, int naveY, int naveAncho, int naveAlto) {
        this.naveX = naveX;
        this.naveY = naveY;
        this.naveAncho = naveAncho;
        this.naveAlto = naveAlto;
        this.naveVelocidad = 10;
        this.naveViva = true;
        
        ImageIcon icono = new ImageIcon(getClass().getResource("/imagenes/invasor6.png"));
        this.imagen = icono.getImage();
        
      
      
    }
    
    public void dibujar(Graphics g) {
        if(naveViva) {
            g.drawImage(imagen, naveX, naveY, naveAncho, naveAlto, null);
        }
    }

    public void moverIzquierda() {
        naveX -= naveVelocidad;
        if (naveX < 0) naveX = 0;
    }
    
    public void moverDerecha(int anchoPanel) {
        naveX += naveVelocidad;
        if (naveX + naveAncho > anchoPanel) naveX = anchoPanel - naveAncho;
    }
    
    public Bala disparar() {
    	
    	   sonidoDisparo.reproducir("/imagenes/disparo.wav");
    	
        return new Bala(naveX + naveAncho/2, naveY);
    }
    
    public Rectangle getBounds() {
        return new Rectangle(naveX, naveY, naveAncho, naveAlto);
    }

    public int getX() { return naveX; }
    public int getY() { return naveY; }
    public int getAncho() { return naveAncho; }
    public int getAlto() { return naveAlto; }
}