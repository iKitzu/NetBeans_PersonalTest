package spacedefender;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;
import javax.swing.Timer;


/**
 * Panel principal del juego
 * Maneja toda la lógica de juego, renderizado y física
 */
public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private static final int PANEL_WIDTH = 800;
    private static final int PANEL_HEIGHT = 600;
    private static final int PLAYER_WIDTH = 40;
    private static final int PLAYER_HEIGHT = 30;
    private static final int ENEMY_WIDTH = 30;
    private static final int ENEMY_HEIGHT = 25;
    private static final int BULLET_WIDTH = 4;
    private static final int BULLET_HEIGHT = 10;
    
    private GameFrame gameFrame;
    private Timer gameTimer;
    private Player player;
    private List<Enemy> enemies;
    private List<Bullet> playerBullets;
    private List<Bullet> enemyBullets;
    private List<Explosion> explosions;
    private List<PowerUp> powerUps;
    
    private int score;
    private int level;
    private int lives;
    private int difficulty;
    private boolean[] keys;
    private boolean gameRunning;
    private long lastEnemySpawn;
    private long lastPowerUpSpawn;
    private int enemySpawnRate;
    private Random random;
    
    private List<Star> stars;
    private int backgroundOffset;
    
    public GamePanel(GameFrame gameFrame) {
        this.gameFrame = gameFrame;
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        
        enemies = new ArrayList<>();
        playerBullets = new ArrayList<>();
        enemyBullets = new ArrayList<>();
        explosions = new ArrayList<>();
        powerUps = new ArrayList<>();
        stars = new ArrayList<>();
        keys = new boolean[256];
        random = new Random();
        
        initializeStars();
        
        gameTimer = new Timer(16, this);
    }
    
    private void initializeStars() {
        for (int i = 0; i < 150; i++) {
            stars.add(new Star(random.nextInt(PANEL_WIDTH), 
                             random.nextInt(PANEL_HEIGHT),
                             random.nextInt(3) + 1));
        }
    }
    
    public void startNewGame(int difficulty) {
        this.difficulty = difficulty;
        this.score = 0;
        this.level = 1;
        this.lives = 3;
        this.gameRunning = true;
        this.lastEnemySpawn = System.currentTimeMillis();
        this.lastPowerUpSpawn = System.currentTimeMillis();
        this.backgroundOffset = 0;
        
        switch (difficulty) {
            case 1: enemySpawnRate = 2000; break;
            case 2: enemySpawnRate = 1500; break;
            case 3: enemySpawnRate = 1000; break;
        }
        
        enemies.clear();
        playerBullets.clear();
        enemyBullets.clear();
        explosions.clear();
        powerUps.clear();
        
        player = new Player(PANEL_WIDTH / 2, PANEL_HEIGHT - 80);
        
        gameTimer.start();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }
    
    private void updateGame() {
        updatePlayer();
        updateBullets();
        updateEnemies();
        updateExplosions();
        updatePowerUps();
        updateBackground();
        checkCollisions();
        spawnEnemies();
        spawnPowerUps();
        checkLevelProgression();
        checkGameOver();
    }
    
    private void updatePlayer() {
        if (keys[KeyEvent.VK_LEFT] && player.getX() > 0) {
            player.moveLeft();
        }
        if (keys[KeyEvent.VK_RIGHT] && player.getX() < PANEL_WIDTH - PLAYER_WIDTH) {
            player.moveRight();
        }
        if (keys[KeyEvent.VK_UP] && player.getY() > PANEL_HEIGHT / 2) {
            player.moveUp();
        }
        if (keys[KeyEvent.VK_DOWN] && player.getY() < PANEL_HEIGHT - PLAYER_HEIGHT - 10) {
            player.moveDown();
        }
        
        if (System.currentTimeMillis() - player.getLastShot() > player.getFireRate()) {
            playerBullets.add(new Bullet(player.getX() + PLAYER_WIDTH / 2, 
                                       player.getY(), -8, true));
            player.updateLastShot();
        }
        
        player.update();
    }
    
    private void updateBullets() {
        playerBullets.removeIf(bullet -> {
            bullet.update();
            return bullet.getY() < -BULLET_HEIGHT;
        });
        enemyBullets.removeIf(bullet -> {
            bullet.update();
            return bullet.getY() > PANEL_HEIGHT;
        });
    }
    
    private void updateEnemies() {
        enemies.removeIf(enemy -> {
            enemy.update();
            if (enemy.canShoot() && random.nextInt(100) < 2) {
                enemyBullets.add(new Bullet(enemy.getX() + ENEMY_WIDTH / 2, 
                                          enemy.getY() + ENEMY_HEIGHT, 5, false));
                enemy.shoot();
            }
            return enemy.getY() > PANEL_HEIGHT;
        });
    }
    
    private void updateExplosions() {
        explosions.removeIf(explosion -> {
            explosion.update();
            return explosion.isFinished();
        });
    }
    
    private void updatePowerUps() {
        powerUps.removeIf(powerUp -> {
            powerUp.update();
            return powerUp.getY() > PANEL_HEIGHT;
        });
    }
    
    private void updateBackground() {
        backgroundOffset += 2;
        if (backgroundOffset >= PANEL_HEIGHT) {
            backgroundOffset = 0;
        }
        for (Star star : stars) {
            star.update();
            if (star.getY() > PANEL_HEIGHT) {
                star.reset(random.nextInt(PANEL_WIDTH), -10);
            }
        }
    }
    
    private void checkCollisions() {
        for (Iterator<Bullet> bulletIt = playerBullets.iterator(); bulletIt.hasNext();) {
            Bullet bullet = bulletIt.next();
            for (Iterator<Enemy> enemyIt = enemies.iterator(); enemyIt.hasNext();) {
                Enemy enemy = enemyIt.next();
                if (bullet.getBounds().intersects(enemy.getBounds())) {
                    explosions.add(new Explosion(enemy.getX(), enemy.getY()));
                    score += enemy.getPoints();
                    if (random.nextInt(10) == 0) {
                        powerUps.add(new PowerUp(enemy.getX(), enemy.getY()));
                    }
                    bulletIt.remove();
                    enemyIt.remove();
                    break;
                }
            }
        }
        
        for (Iterator<Bullet> bulletIt = enemyBullets.iterator(); bulletIt.hasNext();) {
            Bullet bullet = bulletIt.next();
            if (bullet.getBounds().intersects(player.getBounds())) {
                explosions.add(new Explosion(player.getX(), player.getY()));
                lives--;
                player.takeDamage();
                bulletIt.remove();
            }
        }
        
        for (Iterator<Enemy> enemyIt = enemies.iterator(); enemyIt.hasNext();) {
            Enemy enemy = enemyIt.next();
            if (enemy.getBounds().intersects(player.getBounds())) {
                explosions.add(new Explosion(player.getX(), player.getY()));
                explosions.add(new Explosion(enemy.getX(), enemy.getY()));
                lives--;
                player.takeDamage();
                enemyIt.remove();
            }
        }
        
        for (Iterator<PowerUp> powerIt = powerUps.iterator(); powerIt.hasNext();) {
            PowerUp power = powerIt.next();
            if (power.getBounds().intersects(player.getBounds())) {
                player.applyPowerUp(power);
                score += 50;
                powerIt.remove();
            }
        }
    }
    
    private void spawnEnemies() {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastEnemySpawn > enemySpawnRate - (level * 100)) {
            int x = random.nextInt(PANEL_WIDTH - ENEMY_WIDTH);
            enemies.add(new Enemy(x, -ENEMY_HEIGHT, level));
            lastEnemySpawn = currentTime;
        }
    }
    
    private void spawnPowerUps() {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastPowerUpSpawn > 15000) {
            int x = random.nextInt(PANEL_WIDTH - 20);
            powerUps.add(new PowerUp(x, -20));
            lastPowerUpSpawn = currentTime;
        }
    }
    
    private void checkLevelProgression() {
        if (score > level * 1000) {
            level++;
            enemySpawnRate = Math.max(500, enemySpawnRate - 100);
        }
    }
    
    private void checkGameOver() {
        if (lives <= 0) {
            gameRunning = false;
            gameTimer.stop();
            gameFrame.showGameOver(score, level);
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        if (gameRunning) {
            drawBackground(g2d);
            drawGameObjects(g2d);
            drawUI(g2d);
        }
    }
    
    private void drawBackground(Graphics2D g2d) {
        g2d.setColor(Color.WHITE);
        for (Star star : stars) {
            g2d.fillOval(star.getX(), star.getY(), star.getSize(), star.getSize());
        }
    }
    
    private void drawGameObjects(Graphics2D g2d) {
        player.draw(g2d);
        for (Enemy enemy : enemies) {
            enemy.draw(g2d);
        }
        g2d.setColor(Color.CYAN);
        for (Bullet bullet : playerBullets) {
            bullet.draw(g2d);
        }
        g2d.setColor(Color.RED);
        for (Bullet bullet : enemyBullets) {
            bullet.draw(g2d);
        }
        for (PowerUp power : powerUps) {
            power.draw(g2d);
        }
        for (Explosion explosion : explosions) {
            explosion.draw(g2d);
        }
    }
    
    private void drawUI(Graphics2D g2d) {
        g2d.setFont(new Font("Arial", Font.BOLD, 16));
        g2d.setColor(Color.WHITE);
        
        g2d.drawString("Score: " + score, 10, 25);
        g2d.drawString("Level: " + level, 10, 45);
        g2d.drawString("Lives: " + lives, 10, 65);
        
        if (player.getInvulnerable() > 0) {
            g2d.setColor(Color.YELLOW);
            g2d.drawString("INVULNERABLE", PANEL_WIDTH - 120, 25);
        }
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        keys[e.getKeyCode()] = true;
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            gameRunning = false;
            gameTimer.stop();
            gameFrame.showMenu();
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        keys[e.getKeyCode()] = false;
    }
    
    @Override
    public void keyTyped(KeyEvent e) {}
}
