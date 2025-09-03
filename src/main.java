import javax.swing.*;
import java.awt.*;

public class main {
	
	private static Font fuenteArcade;
	
    public static void main(String[] args) {
    	
    	cargarFuente();
    	
    	Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    	int anchoPantalla = screenSize.width;
    	int altoPantalla = screenSize.height;
    	
    	int anchoBoton = (int)(anchoPantalla * 0.2);
    	int altoBoton  = (int)(altoPantalla * 0.1);
    	
    	int xBoton = (anchoPantalla - anchoBoton) / 2 - 20;
    	int yBotonJugar = (int)(altoPantalla * 0.64);    
    	int yBotonSalir = (int)(altoPantalla * 0.72);
    	
        JFrame menu = new JFrame("Space Invaders - Menu");
        menu.setUndecorated(true); 
        menu.setExtendedState(JFrame.MAXIMIZED_BOTH); 
        menu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menu.setLocationRelativeTo(null);
        
        JPanel fondo = new JPanel() {
            private Image imagen = new ImageIcon(getClass().getResource("/imagenes/imagenFondo9.jpg")).getImage();
            
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
            }
        };
        fondo.setLayout(null);
        
        ImageIcon iconOriginalJugar = new ImageIcon(main.class.getResource("/imagenes/botonJugar.png"));
        Image imgEscaladaJugar = iconOriginalJugar.getImage().getScaledInstance(300, 100, Image.SCALE_SMOOTH);
        JButton btnJugar = new JButton(new ImageIcon(imgEscaladaJugar));
        btnJugar.setBounds(xBoton, yBotonJugar, anchoBoton, altoBoton);
        btnJugar.setBorderPainted(false);
        btnJugar.setContentAreaFilled(false);
        btnJugar.setFocusPainted(false);
        btnJugar.setOpaque(false);
        
        ImageIcon iconOriginalSalir = new ImageIcon(main.class.getResource("/imagenes/botonSalir.png"));
        Image imgEscaladaSalir = iconOriginalSalir.getImage().getScaledInstance(300, 115, Image.SCALE_SMOOTH);
        JButton btnSalir = new JButton(new ImageIcon(imgEscaladaSalir));
        btnSalir.setBounds(xBoton, yBotonSalir, anchoBoton, altoBoton);
        btnSalir.setBorderPainted(false);
        btnSalir.setContentAreaFilled(false);
        btnSalir.setFocusPainted(false);
        btnSalir.setOpaque(false);
        
        btnJugar.addActionListener(e -> {
            menu.dispose();
            
            JFrame ventanaJuego = new JFrame("Space Invaders");
            PanelJuego panelJuego = new PanelJuego();
            ventanaJuego.add(panelJuego);

            ventanaJuego.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventanaJuego.setUndecorated(true); 
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            GraphicsDevice gd = ge.getDefaultScreenDevice();
            gd.setFullScreenWindow(ventanaJuego); 
            ventanaJuego.setVisible(true);
        });

        btnSalir.addActionListener(e -> System.exit(0));

        fondo.add(btnJugar);
        fondo.add(btnSalir);

        menu.setContentPane(fondo);
        menu.setVisible(true);
    }
    
    private static void cargarFuente() {
        try {
            fuenteArcade = Font.createFont(
                Font.TRUETYPE_FONT,
                main.class.getResourceAsStream("/fuentes/PressStart2P.ttf")
            );
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(fuenteArcade);
        } catch (Exception e) {
            e.printStackTrace();
            fuenteArcade = new Font("Arial", Font.BOLD, 20);
        }
    }
}