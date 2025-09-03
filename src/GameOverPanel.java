import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.InputStream;

public class GameOverPanel extends JPanel {
    private JFrame ventanaPrincipal;
    private int puntajeFinal;

    private static Font fuenteArcade;
    private Image fondoGameOver;

    public GameOverPanel(JFrame ventanaPrincipal, int puntajeFinal) {
        this.ventanaPrincipal = ventanaPrincipal;
        this.puntajeFinal = puntajeFinal;
        
        cargarFuente();
        
        try {
            fondoGameOver = new ImageIcon(getClass().getResource("/imagenes/imagenFondo8.jpg")).getImage();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        this.setLayout(null);
        this.setFocusable(true);
        
        mostrarElementosGameOver();
    }
    
    private void mostrarElementosGameOver() {
        JLabel lblPuntajeFinal = new JLabel("Puntaje Final: " + puntajeFinal);
        lblPuntajeFinal.setFont(fuenteArcade.deriveFont(20f));
        lblPuntajeFinal.setForeground(new Color(244, 225, 193));
        lblPuntajeFinal.setBounds(ventanaPrincipal.getWidth() / 2 - 150, ventanaPrincipal.getHeight() / 2, 400, 100);
        this.add(lblPuntajeFinal);
        
        try {
            ImageIcon iconRevancha = new ImageIcon(getClass().getResource("/imagenes/botonReintentar.png"));
            Image imgRevancha = iconRevancha.getImage().getScaledInstance(300, 100, Image.SCALE_SMOOTH);
            JButton btnRevancha = new JButton(new ImageIcon(imgRevancha));
            btnRevancha.setBounds(ventanaPrincipal.getWidth() / 2 - 150, ventanaPrincipal.getHeight() / 2 + 80, 300, 80);
            btnRevancha.setBorderPainted(false);
            btnRevancha.setContentAreaFilled(false);
            btnRevancha.setFocusPainted(false);
            btnRevancha.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    reiniciarJuego();
                }
            });
            this.add(btnRevancha);
            
            ImageIcon iconSalir = new ImageIcon(getClass().getResource("/imagenes/botonSalir.png"));
            Image imgSalir = iconSalir.getImage().getScaledInstance(320, 90, Image.SCALE_SMOOTH);
            JButton btnSalir = new JButton(new ImageIcon(imgSalir));
            btnSalir.setBounds(ventanaPrincipal.getWidth() / 2 - 150, ventanaPrincipal.getHeight() / 2 + 140, 300, 80);
            btnSalir.setBorderPainted(false);
            btnSalir.setContentAreaFilled(false);
            btnSalir.setFocusPainted(false);
            btnSalir.addActionListener(e -> System.exit(0));
            this.add(btnSalir);
            
        } catch (Exception e) {
            e.printStackTrace();
            
            JButton btnRevancha = new JButton("Reiniciar");
            btnRevancha.setBounds(ventanaPrincipal.getWidth() / 2 - 125, ventanaPrincipal.getHeight() / 2 - 50, 250, 60);
            btnRevancha.addActionListener(p -> reiniciarJuego());
            this.add(btnRevancha);
            
            JButton btnSalir = new JButton("Salir");
            btnSalir.setBounds(ventanaPrincipal.getWidth() / 2 - 125, ventanaPrincipal.getHeight() / 2 + 50, 250, 60);
            btnSalir.addActionListener(ñ -> System.exit(0));
            this.add(btnSalir);
        }
    }
    
    
    
    private void reiniciarJuego() {
        PanelJuego nuevoJuego = new PanelJuego();
        
        ventanaPrincipal.setContentPane(nuevoJuego);
     
        ventanaPrincipal.revalidate();
        
        nuevoJuego.requestFocusInWindow();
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
        if (fondoGameOver != null) {
            g.drawImage(fondoGameOver, 0, 0, getWidth(), getHeight(), this);
        }
    }
}