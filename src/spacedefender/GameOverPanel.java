package spacedefender;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Panel de Game Over
 * Muestra puntuación final y opciones para continuar
 */
public class GameOverPanel extends JPanel implements ActionListener {
    private GameFrame gameFrame;
    private JButton menuButton, exitButton;
    private int finalScore, finalLevel;
    
    public GameOverPanel(GameFrame gameFrame) {
        this.gameFrame = gameFrame;
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.BLACK);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setFocusable(true);
        
        createComponents();
    }
    
    private void createComponents() {
        add(Box.createVerticalGlue());
        
        JLabel gameOverLabel = new JLabel("GAME OVER");
        gameOverLabel.setFont(new Font("Arial", Font.BOLD, 48));
        gameOverLabel.setForeground(Color.RED);
        gameOverLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(gameOverLabel);
        
        add(Box.createRigidArea(new Dimension(0, 30)));
        
        menuButton = createStyledButton("MENU PRINCIPAL");
        exitButton = createStyledButton("SALIR");
        
        add(menuButton);
        add(Box.createRigidArea(new Dimension(0, 15)));
        add(exitButton);
        
        add(Box.createVerticalGlue());
    }
    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 20));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(100, 50, 50));
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(250, 50));
        button.addActionListener(this);
        return button;
    }
    
    public void setScore(int score, int level) {
        this.finalScore = score;
        this.finalLevel = level;
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        g2d.setFont(new Font("Arial", Font.BOLD, 24));
        g2d.setColor(Color.CYAN);
        
        String scoreText = "Puntuación Final: " + finalScore;
        String levelText = "Nivel Alcanzado: " + finalLevel;
        
        FontMetrics fm = g2d.getFontMetrics();
        int scoreWidth = fm.stringWidth(scoreText);
        int levelWidth = fm.stringWidth(levelText);
        
        g2d.drawString(scoreText, (getWidth() - scoreWidth) / 2, 300);
        g2d.drawString(levelText, (getWidth() - levelWidth) / 2, 330);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == menuButton) {
            gameFrame.showMenu();
        } else if (e.getSource() == exitButton) {
            System.exit(0);
        }
    }
}
