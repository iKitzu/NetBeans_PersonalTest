package spacedefender;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.util.Random;

/**
 * Clase que representa a los enemigos
 * Diferentes tipos con comportamientos únicos
 */
public class Enemy {
    private double x, y;
    private int speed;
    private int health;
    private int points;
    private EnemyType type;
    private long lastShot;
    private Color color;
    private Random random;
    private double angle;
    
    public enum EnemyType {
        BASIC, FAST, HEAVY, ZIGZAG
    }
    
    public Enemy(int x, int y, int level) {
        this.x = x;
        this.y = y;
        this.lastShot = 0;
        this.random = new Random();
        this.angle = 0;
        
        int typeRoll = random.nextInt(100);
        if (typeRoll < 50) {
            type = EnemyType.BASIC;
        } else if (typeRoll < 70) {
            type = EnemyType.FAST;
        } else if (typeRoll < 85) {
            type = EnemyType.HEAVY;
        } else {
            type = EnemyType.ZIGZAG;
        }
        
        setupEnemyProperties(level);
    }
    
    private void setupEnemyProperties(int level) {
        switch (type) {
            case BASIC:
                speed = 2 + level / 2;
                health = 1;
                points = 100;
                color = Color.RED;
                break;
            case FAST:
                speed = 4 + level / 2;
                health = 1;
                points = 150;
                color = Color.YELLOW;
                break;
            case HEAVY:
                speed = 1 + level / 3;
                health = 3;
                points = 300;
                color = Color.MAGENTA;
                break;
            case ZIGZAG:
                speed = 3 + level / 2;
                health = 2;
                points = 200;
                color = Color.ORANGE;
                break;
        }
    }
    
    public void update() {
        switch (type) {
            case BASIC:
            case FAST:
            case HEAVY:
                y += speed;
                break;
            case ZIGZAG:
                y += speed;
                angle += 0.1;
                x += Math.sin(angle) * 2;
                break;
        }
    }
    
    public boolean canShoot() {
        return System.currentTimeMillis() - lastShot > 1500;
    }
    
    public void shoot() {
        lastShot = System.currentTimeMillis();
    }
    
    public void draw(Graphics2D g2d) {
        AffineTransform oldTransform = g2d.getTransform();
        g2d.translate(x, y);
        
        switch (type) {
            case BASIC:
                drawBasicEnemy(g2d);
                break;
            case FAST:
                drawFastEnemy(g2d);
                break;
            case HEAVY:
                drawHeavyEnemy(g2d);
                break;
            case ZIGZAG:
                drawZigzagEnemy(g2d);
                break;
        }
        
        g2d.setTransform(oldTransform);
    }
    
    private void drawBasicEnemy(Graphics2D g2d) {
        g2d.setColor(color);
        int[] xPoints = {15, 5, 25, 15};
        int[] yPoints = {25, 0, 0, 10};
        g2d.fillPolygon(xPoints, yPoints, 4);
        g2d.setColor(Color.WHITE);
        g2d.fillOval(13, 8, 4, 4);
    }
    
    private void drawFastEnemy(Graphics2D g2d) {
        g2d.setColor(color);
        int[] xPoints = {15, 0, 30, 15};
        int[] yPoints = {25, 5, 5, 0};
        g2d.fillPolygon(xPoints, yPoints, 4);
        g2d.setColor(Color.WHITE);
        g2d.drawLine(5, 15, 0, 20);
        g2d.drawLine(25, 15, 30, 20);
    }
    
    private void drawHeavyEnemy(Graphics2D g2d) {
        g2d.setColor(color);
        g2d.fillRect(5, 0, 20, 25);
        g2d.setColor(Color.DARK_GRAY);
        g2d.fillRect(7, 2, 16, 4);
        g2d.fillRect(7, 19, 16, 4);
        g2d.setColor(Color.RED);
        g2d.fillOval(13, 10, 4, 4);
    }
    
    private void drawZigzagEnemy(Graphics2D g2d) {
        g2d.setColor(color);
        g2d.fillOval(5, 5, 20, 15);
        g2d.setColor(Color.WHITE);
        g2d.fillOval(10, 8, 3, 3);
        g2d.fillOval(17, 8, 3, 3);
        g2d.setStroke(new BasicStroke(2));
        g2d.setColor(new Color(255, 165, 0, 150));
        g2d.drawLine(15, 20, 15, 30);
    }
    
    public Rectangle getBounds() {
        return new Rectangle((int)x, (int)y, 30, 25);
    }
    
    public double getX() { return x; }
    public double getY() { return y; }
    public int getPoints() { return points; }
    public int getHealth() { return health; }
}
