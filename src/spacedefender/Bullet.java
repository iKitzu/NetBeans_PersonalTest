package spacedefender;

import java.awt.*;

/**
 * Clase que representa las balas del juego
 * Tanto del jugador como de los enemigos
 */
public class Bullet {
    private double x, y;
    private int speed;
    private boolean isPlayerBullet;
    private Color color;
    
    public Bullet(double x, double y, int speed, boolean isPlayerBullet) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.isPlayerBullet = isPlayerBullet;
        this.color = isPlayerBullet ? Color.CYAN : Color.RED;
    }
    
    public void update() {
        y += speed;
    }
    
    public void draw(Graphics2D g2d) {
        g2d.setColor(color);
        
        if (isPlayerBullet) {
            g2d.setStroke(new BasicStroke(3));
            g2d.drawLine((int)x, (int)y, (int)x, (int)y + 10);
            
            g2d.setColor(Color.WHITE);
            g2d.setStroke(new BasicStroke(1));
            g2d.drawLine((int)x, (int)y, (int)x, (int)y + 10);
        } else {
            g2d.fillOval((int)x - 2, (int)y, 4, 8);
        }
    }
    
    public Rectangle getBounds() {
        return new Rectangle((int)x - 2, (int)y, 4, 10);
    }
    
    public double getX() { return x; }
    public double getY() { return y; }
    public boolean isPlayerBullet() { return isPlayerBullet; }
}
