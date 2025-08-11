package spacedefender;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

/**
 * Panel del menú principal
 * Permite seleccionar dificultad y comenzar el juego
 */
public class MenuPanel extends JPanel implements ActionListener {
    private GameFrame gameFrame;
    private JButton easyButton, mediumButton, hardButton, exitButton;
    private Timer animationTimer;
    private int starOffset = 0;
    
    public MenuPanel(GameFrame gameFrame) {
        this.gameFrame = gameFrame;
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.BLACK);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        
        createButtons();
        startBackgroundAnimation();
        setFocusable(true);
    }
    
    private void createButtons() {
        add(Box.createVerticalGlue());
        
        JLabel title = new JLabel("SPACE DEFENDER");
        title.setFont(new Font("Arial", Font.BOLD, 48));
        title.setForeground(Color.CYAN);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(title);
        
        add(Box.createRigidArea(new Dimension(0, 50)));
        
        easyButton = createStyledButton("FÁCIL");
        mediumButton = createStyledButton("MEDIO");
        hardButton = createStyledButton("DIFÍCIL");
        exitButton = createStyledButton("SALIR");
        
        add(easyButton);
        add(Box.createRigidArea(new Dimension(0, 15)));
        add(mediumButton);
        add(Box.createRigidArea(new Dimension(0, 15)));
        add(hardButton);
        add(Box.createRigidArea(new Dimension(0, 30)));
        add(exitButton);
        
        add(Box.createVerticalGlue());
    }
    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 24));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(50, 50, 100));
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(200, 50));
        button.addActionListener(this);
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(100, 100, 150));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(50, 50, 100));
            }
        });
        
        return button;
    }
    
    private void startBackgroundAnimation() {
        animationTimer = new Timer(50, e -> {
            starOffset = (starOffset + 1) % 600;
            repaint();
        });
        animationTimer.start();
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        Random rand = new Random(42);
        for (int i = 0; i < 100; i++) {
            int x = rand.nextInt(getWidth());
            int y = (rand.nextInt(getHeight() * 2) - starOffset) % (getHeight() + 100);
            if (y >= -10 && y <= getHeight() + 10) {
                g2d.setColor(Color.WHITE);
                g2d.fillOval(x, y, 2, 2);
            }
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == easyButton) {
            gameFrame.startGame(1);
        } else if (e.getSource() == mediumButton) {
            gameFrame.startGame(2);
        } else if (e.getSource() == hardButton) {
            gameFrame.startGame(3);
        } else if (e.getSource() == exitButton) {
            System.exit(0);
        }
    }
}
