package spacedefender;

import java.awt.*;
import java.awt.geom.AffineTransform;

/**
 * Clase que representa al jugador
 * Maneja movimiento, disparos y power-ups
 */
public class Player {
    private double x, y;
    private int speed;
    private long lastShot;
    private int fireRate;
    private int invulnerableTime;
    private boolean hasShield;
    private int shieldTime;
    private Color color;
    
    public Player(int x, int y) {
        this.x = x;
        this.y = y;
        this.speed = 5;
        this.fireRate = 200;
        this.lastShot = 0;
        this.invulnerableTime = 0;
        this.hasShield = false;
        this.shieldTime = 0;
        this.color = Color.GREEN;
    }
    
    public void moveLeft() { x -= speed; }
    public void moveRight() { x += speed; }
    public void moveUp() { y -= speed; }
    public void moveDown() { y += speed; }
    
    public void update() {
        if (invulnerableTime > 0) invulnerableTime--;
        if (shieldTime > 0) {
            shieldTime--;
            if (shieldTime <= 0) hasShield = false;
        }
    }
    
    public void takeDamage() {
        if (!hasShield && invulnerableTime <= 0) {
            invulnerableTime = 120;
        }
    }
    
    public void applyPowerUp(PowerUp powerUp) {
        switch (powerUp.getType()) {
            case SPEED:
                speed = Math.min(8, speed + 1);
                break;
            case FIRE_RATE:
                fireRate = Math.max(100, fireRate - 50);
                break;
            case SHIELD:
                hasShield = true;
                shieldTime = 600;
                break;
        }
    }
    
    public void draw(Graphics2D g2d) {
        AffineTransform oldTransform = g2d.getTransform();
        if (invulnerableTime > 0 && invulnerableTime % 10 < 5) {
            return;
        }
        g2d.translate(x, y);
        
        if (hasShield) {
            g2d.setColor(new Color(0, 255, 255, 100));
            g2d.fillOval(-5, -5, 50, 40);
            g2d.setStroke(new BasicStroke(2));
            g2d.setColor(Color.CYAN);
            g2d.drawOval(-5, -5, 50, 40);
        }
        
        g2d.setColor(color);
        int[] xPoints = {20, 10, 30, 20};
        int[] yPoints = {0, 30, 30, 15};
        g2d.fillPolygon(xPoints, yPoints, 4);
        
        g2d.setColor(Color.WHITE);
        g2d.fillOval(18, 8, 4, 4);
        
        g2d.setColor(Color.ORANGE);
        g2d.fillRect(12, 30, 4, 6);
        g2d.fillRect(24, 30, 4, 6);
        
        g2d.setTransform(oldTransform);
    }
    
    public Rectangle getBounds() {
        return new Rectangle((int)x, (int)y, 40, 30);
    }
    
    public double getX() { return x; }
    public double getY() { return y; }
    public long getLastShot() { return lastShot; }
    public int getFireRate() { return fireRate; }
    public int getInvulnerable() { return invulnerableTime; }
    public void updateLastShot() { lastShot = System.currentTimeMillis(); }
}
