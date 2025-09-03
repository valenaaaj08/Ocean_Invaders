import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.io.InputStream;

public class PanelJuego extends JPanel implements ActionListener, KeyListener {
    private Jugador jugador;
    private Timer timer;

    private int anchoPanel;
    private int altoPanel;

    private int naveAncho = 80;
    private int naveAlto = 50;

    boolean izquierdaPresionada = false;
    boolean derechaPresionada = false;

    private int vidas = 3;
    private int nivel = 1;
    private int puntaje = 0;

    private boolean gameOver = false;
    private boolean enPausa = false;
    
    private static Font fuenteArcade;

    private List<Invasor> invasores;
    private List<Bala> balas;
    private List<BalaInvasor> balasInvasores;

    private Image fondoJuego;

    private int invasorVelocidad = 2;
    private boolean moviendoDerecha = true;

    private long tiempoUltimoDisparo = 0;
    private final long cooldownDisparo = 350;

    private Random random = new Random();
    private long ultimoSuicida = System.currentTimeMillis();
    private long intervaloSuicida = 10000;

    public PanelJuego() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setBackground(Color.BLACK);

        anchoPanel = screenSize.width;
        altoPanel = screenSize.height;
        
        naveAncho = (int)(anchoPanel * 0.05);   
        naveAlto  = (int)(altoPanel * 0.07);   

        jugador = new Jugador(anchoPanel / 2, altoPanel - (int)(altoPanel * 0.1), naveAncho, naveAlto);

        invasores = new ArrayList<>();
        balas = new ArrayList<>();
        balasInvasores = new ArrayList<>();

        try {
            fondoJuego = new ImageIcon(getClass().getResource("/imagenes/imagenFondo7.jpg")).getImage();
        } catch (Exception e) {
            e.printStackTrace();
        }

        random = new Random();

        cargarFuente();
        cargarNivel(nivel);

        timer = new Timer(20, this);
        timer.start();

        addKeyListener(this);
        setFocusable(true);
        
        ReproductorDeMusica musica = new ReproductorDeMusica();
        musica.reproducirMusica("/imagenes/musicpack_008_coral.wav");
    }
    

    @Override
    public void addNotify() {
        super.addNotify();
        requestFocusInWindow();
    }

    private void cargarNivel(int nivel) {
        invasores.clear();
        balas.clear();
        balasInvasores.clear();

        int filas = 1 + nivel;
        int columnas = 1 + nivel;
        int anchoInv = (int)(anchoPanel * 0.04);
        int altoInv  = (int)(altoPanel * 0.05);
        int separacionX = (int)(anchoPanel * 0.02);
        int separacionY = (int)(altoPanel * 0.03);
        
        int offsetX = (int)(anchoPanel * 0.1); 
        int offsetY = (int)(altoPanel * 0.1) - 50; 

        String[] rutasInvasores = {"/imagenes/invasor5.png", "/imagenes/invasor2.png", "/imagenes/invasor3.png"};

        for (int fila = 0; fila < filas; fila++) {
            for (int col = 0; col < columnas; col++) {
            	int x = offsetX + col * (anchoInv + separacionX);
            	int y = offsetY + fila * (altoInv + separacionY);

                String imagenInvasor = rutasInvasores[random.nextInt(rutasInvasores.length)];

                int vidasInv;
                switch (imagenInvasor) {
                    case "/imagenes/invasor3.png":
                        vidasInv = 3;
                        break;
                    case "/imagenes/invasor2.png":
                        vidasInv = 2;
                        break;
                    case "/imagenes/invasor5.png":
                    default:
                        vidasInv = 1;
                        break;
                }

                invasores.add(new Invasor(x, y, anchoInv, altoInv, imagenInvasor, vidasInv));
            }
        }

        invasorVelocidad = 2 + nivel;
        moviendoDerecha = true;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (fondoJuego != null) {
            g.drawImage(fondoJuego, 0, 0, getWidth(), getHeight(), this);
        }
        
        if (!gameOver) {
            jugador.dibujar(g);

            for (Invasor inv : invasores) {
                inv.dibujar(g);
            }

            for (Bala bala : balas) {
                bala.dibujar(g);
            }

            for (BalaInvasor bala : balasInvasores) {
                bala.dibujar(g);
            }

            g.setColor(new Color(244, 225, 193));
            g.setFont(fuenteArcade.deriveFont(20f));
            g.drawString("Vidas: " + vidas, 10, 30);
            g.drawString("Nivel: " + nivel, 10, 60);
            g.drawString("Puntaje: " + puntaje, 10, 90);
        }
        
        if (enPausa) {
            g.setFont(fuenteArcade.deriveFont(40f));
            g.setColor(Color.YELLOW);
            g.drawString("PAUSA", anchoPanel/2 - 100, altoPanel/2);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameOver) {
            return;
        }

        moverInvasores();

        for (int i = 0; i < invasores.size(); i++) {
            Invasor inv = invasores.get(i);
            if (random.nextDouble() < 0.0001 * nivel) {
                balasInvasores.add(new BalaInvasor(inv.getX() + inv.getAncho() / 2, inv.getY()));
            }
        }

        for (int i = 0; i < balas.size(); i++) {
            Bala bala = balas.get(i);
            bala.mover();

            if (!bala.esVisible()) {
                balas.remove(i);
                i--;
                continue;
            }

            for (int j = 0; j < invasores.size(); j++) {
                Invasor inv = invasores.get(j);

                if (bala.getBounds().intersects(inv.getBounds())) {
                    balas.remove(i);
                    i--;
                    inv.recibirDanio();
                    if (!inv.estaVivo()) {
                        invasores.remove(j);
                        puntaje += 10;
                    }
                    break;
                }
            }
        }

        for (int i = 0; i < balasInvasores.size(); i++) {
            BalaInvasor bala = balasInvasores.get(i);
            bala.mover();

            if (!bala.esVisible()) {
                balasInvasores.remove(i);
                i--;
                continue;
            }

            if (bala.getBounds().intersects(jugador.getBounds())) {
                balasInvasores.remove(i);
                i--;
                perderVida();
            }
        }

     for (int i = 0; i < balas.size(); i++) {
         Bala bala = balas.get(i);
         for (int j = balasInvasores.size() - 1; j >= 0; j--) {
             BalaInvasor balaInvasor = balasInvasores.get(j);

             if (bala.getBounds().intersects(balaInvasor.getBounds())) {
                 balas.remove(i);
                 balasInvasores.remove(j);
                 i--; 
                 break; 
             }
         }
     }

     if (System.currentTimeMillis() - ultimoSuicida > intervaloSuicida) {
         if (!invasores.isEmpty()) {
             int indiceSuicida = random.nextInt(invasores.size());
             Invasor invasorSuicida = invasores.get(indiceSuicida);
             invasorSuicida.setEsSuicida(true);

             ultimoSuicida = System.currentTimeMillis();
             intervaloSuicida = random.nextInt(20000) + 10000; 
         }
     }
     
     for (int i = 0; i < invasores.size(); i++) {
         Invasor invasor = invasores.get(i);
         if (invasor.getBounds().intersects(jugador.getBounds())) {
        	    if (invasor.esSuicida()) {
        	        invasores.remove(i);
        	        perderVida();
        	        break;
        	    }
        	}
     }
             
             

        if (izquierdaPresionada) {
            jugador.moverIzquierda();
        }

        if (derechaPresionada) {
            jugador.moverDerecha(anchoPanel);
        }

        if (invasores.isEmpty()) {
            if (nivel < 8) {
                nivel++;
                cargarNivel(nivel);
            } else {
                gameOver = true;
                timer.stop();

                SwingUtilities.invokeLater(() -> {
                    JFrame ventanaPrincipal = (JFrame) SwingUtilities.getWindowAncestor(this);
                    if (ventanaPrincipal != null) {
                        ventanaPrincipal.setContentPane(new WinPanel(ventanaPrincipal, puntaje));
                        ventanaPrincipal.revalidate();
                        ventanaPrincipal.repaint();
                    }
                });
            }
        }


        repaint();
        
        for (Invasor invasor : invasores) {
            if (invasor.esSuicida()) {
                invasor.moverHacia(jugador.getX(), jugador.getY());
            } else {
                if (moviendoDerecha) {
                    invasor.moverDerecha();
                } else {
                    invasor.moverIzquierda();
                }
            }
        }
    }

    public void moverInvasores() {
        boolean cambiarDireccion = false;

        for (Invasor inv : invasores) {
            if (moviendoDerecha) {
                inv.moverDerecha();
            } else {
                inv.moverIzquierda();
            }

            if (inv.getX() + inv.getAncho() > anchoPanel || inv.getX() < 0) {
                cambiarDireccion = true;
            }
        }

        if (cambiarDireccion) {
            moviendoDerecha = !moviendoDerecha;
            for (Invasor inv : invasores) {
                inv.bajarFila(20);
            }
        }
    }

    public void perderVida() {
        vidas--;
        if (vidas <= 0) {
            gameOver = true;
            timer.stop();
            
            SwingUtilities.invokeLater(() -> {
                JFrame ventanaPrincipal = (JFrame) SwingUtilities.getWindowAncestor(this);
                if (ventanaPrincipal != null) {
                    ventanaPrincipal.setContentPane(new GameOverPanel(ventanaPrincipal, puntaje));
                    ventanaPrincipal.revalidate();
                    ventanaPrincipal.repaint();
                }
            });
        }
    }

    private static void cargarFuente() {
        try {
            InputStream is = main.class.getResourceAsStream("/fuentes/PressStart2P.ttf");
            if (is != null) {
                fuenteArcade = Font.createFont(Font.TRUETYPE_FONT, is);
                GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
                ge.registerFont(fuenteArcade);
            } else {
            }
        } catch (Exception e) {
            e.printStackTrace();
            fuenteArcade = new Font("Arial", Font.BOLD, 20);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (gameOver) return;

        int tecla = e.getKeyCode();

        if (tecla == KeyEvent.VK_LEFT) {
            izquierdaPresionada = true;
        }

        if (tecla == KeyEvent.VK_RIGHT) {
            derechaPresionada = true;
        }

        if (tecla == KeyEvent.VK_SPACE) {
            long ahora = System.currentTimeMillis();
            if (ahora - tiempoUltimoDisparo >= cooldownDisparo) {
                balas.add(jugador.disparar());
                tiempoUltimoDisparo = ahora;
            }
        }
        
        if (tecla == KeyEvent.VK_N) {
            if (nivel < 8) {
        	nivel++;
            cargarNivel(nivel);
            }
        }
        
        if (tecla == KeyEvent.VK_ESCAPE) {
            enPausa = !enPausa;   
            if (enPausa) {
                timer.stop();   
            } else {
                timer.start();    
            }
            repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int tecla = e.getKeyCode();
        if (tecla == KeyEvent.VK_LEFT) {
            izquierdaPresionada = false;
        }
        if (tecla == KeyEvent.VK_RIGHT) {
            derechaPresionada = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}