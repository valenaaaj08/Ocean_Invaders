import javax.swing.*;
import java.awt.*;
import java.io.InputStream;

public class WinPanel extends JPanel {
    private Image imagenVictoria;
    private static Font fuenteArcade;
    
    public WinPanel(JFrame ventana, int puntaje) {
        setLayout(null);
        
        cargarFuente();
        
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int anchoPantalla = screenSize.width;
        int altoPantalla = screenSize.height;
        int anchoBoton = (int)(anchoPantalla * 0.25);  
        int altoBoton  = (int)(altoPantalla * 0.08);  

        int xBoton = (anchoPantalla - anchoBoton) / 2; 
        int yBoton = (int)(altoPantalla * 0.7); 
        
        int anchoLbl = (int)(anchoPantalla * 0.3);
        int altoLbl  = (int)(altoPantalla * 0.06);

        int xLbl = (anchoPantalla - anchoLbl) / 2 + 65;
        int yLbl = (int)(altoPantalla * 0.8);
        
        imagenVictoria = new ImageIcon(getClass().getResource("/imagenes/imagenJuegoGanado.png")).getImage();

        JButton btnMenu = new JButton("Volver al Menu");
        btnMenu.setBounds(xBoton, yBoton, 500, 80);
        btnMenu.setFont(fuenteArcade.deriveFont(Font.PLAIN, 20f)); 
        btnMenu.setForeground(Color.WHITE);
        btnMenu.setBackground(new Color(0, 0, 0, 180)); 
        btnMenu.setFocusPainted(false);
        btnMenu.addActionListener(e -> {
            ventana.dispose();
            main.main(null);
        });
        add(btnMenu);

        JLabel lblPuntaje = new JLabel("Puntaje final: " + puntaje, SwingConstants.CENTER);
        lblPuntaje.setBounds(xLbl, yLbl, 500, 50);
        lblPuntaje.setFont(fuenteArcade.deriveFont(Font.PLAIN, 20f)); 
        lblPuntaje.setForeground(Color.WHITE);
        add(lblPuntaje);
    }
    
    private static void cargarFuente() {
        try {
            InputStream is = WinPanel.class.getResourceAsStream("/fuentes/PressStart2P.ttf");
            if (is != null) {
                fuenteArcade = Font.createFont(Font.TRUETYPE_FONT, is);
                GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
                ge.registerFont(fuenteArcade);
            } else {
                fuenteArcade = new Font("Arial", Font.BOLD, 20); 
            }
        } catch (Exception e) {
            e.printStackTrace();
            fuenteArcade = new Font("Arial", Font.BOLD, 20);
        }
    }
    
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (imagenVictoria != null) {
            g.drawImage(imagenVictoria, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
