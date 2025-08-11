package spacedefender;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana principal del juego
 * Maneja la interfaz gráfica principal y los menús
 */
public class GameFrame extends JFrame {
    private GamePanel gamePanel;
    private MenuPanel menuPanel;
    private GameOverPanel gameOverPanel;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    
    public GameFrame() {
        initializeFrame();
        initializePanels();
        setupCardLayout();
        setVisible(true);
    }
    
    private void initializeFrame() {
        setTitle("Space Defender");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
    }
    
    private void initializePanels() {
        menuPanel = new MenuPanel(this);
        gamePanel = new GamePanel(this);
        gameOverPanel = new GameOverPanel(this);
    }
    
    private void setupCardLayout() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        mainPanel.add(menuPanel, "MENU");
        mainPanel.add(gamePanel, "GAME");
        mainPanel.add(gameOverPanel, "GAMEOVER");
        
        add(mainPanel);
        pack();
        
        showMenu();
    }
    
    public void showMenu() {
        cardLayout.show(mainPanel, "MENU");
        menuPanel.requestFocusInWindow();
    }
    
    public void startGame(int difficulty) {
        gamePanel.startNewGame(difficulty);
        cardLayout.show(mainPanel, "GAME");
        gamePanel.requestFocusInWindow();
    }
    
    public void showGameOver(int score, int level) {
        gameOverPanel.setScore(score, level);
        cardLayout.show(mainPanel, "GAMEOVER");
        gameOverPanel.requestFocusInWindow();
    }
}
