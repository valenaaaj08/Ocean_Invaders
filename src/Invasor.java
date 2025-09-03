import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import javax.swing.ImageIcon;

public class Invasor {
	
	private int invasorX, invasorY;
	private int invasorAncho, invasorAlto;
	private int invasorVelocidad;
	private Image imagen;
	private int vidas;
	
	private boolean esSuicida = false;
	private int velocidadSuicida = 4;

	public Invasor (int invasorX, int invasorY, int invasorAncho, int invasorAlto, String rutaImagen, int vidas) {
		this.invasorX = invasorX;
		this.invasorY = invasorY;
		this.invasorAncho = invasorAncho;
		this.invasorAlto = invasorAlto;
		this.invasorVelocidad = 2;
        this.vidas = vidas;
		
		ImageIcon icono = new ImageIcon(getClass().getResource(rutaImagen));
        this.imagen = icono.getImage();
	}
	
    public void setImagen(Image img) {
        this.imagen = img;
    }

	public void dibujar(Graphics g) {
		g.setColor(Color.red);
		g.drawImage(imagen, invasorX, invasorY, invasorAncho, invasorAlto, null);
	}
	
	public Rectangle getBounds() {
	    return new Rectangle(invasorX, invasorY, invasorAncho, invasorAlto);
	}
	
	public void moverDerecha() {
	    invasorX += invasorVelocidad; 
	}
	
	public void moverIzquierda() {
	    invasorX -= invasorVelocidad;
	}
	
	public void bajarFila(int cantidad) {
	    invasorY += cantidad;
	}

    public void recibirDanio() {
        this.vidas--;
    }

    public boolean estaVivo() {
        return this.vidas > 0;
    }
    
    public void moverHacia(int xDestino, int yDestino) {
        if (invasorX < xDestino) {
            invasorX += velocidadSuicida;
        } else if (invasorX > xDestino) {
            invasorX -= velocidadSuicida;
        }

        if (invasorY < yDestino) {
            invasorY += velocidadSuicida;
        }
    }
    
    public boolean esSuicida() {
        return esSuicida;
    }

    public void setEsSuicida(boolean esSuicida) {
        this.esSuicida = esSuicida;
    }
	
	public int getY() { return invasorY; }
	public int getX() { return invasorX; }
	public int getAncho() { return invasorAncho; }
	public int getAlto() { return invasorAlto; }
}