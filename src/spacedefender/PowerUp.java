package spacedefender;

import java.awt.*;
import java.util.Random;

/**
 * Clase que representa los power-ups del juego
 * Mejoran las habilidades del jugador temporalmente
 */
public class PowerUp {
    private double x, y;
    private int speed;
    private PowerUpType type;
    private Color color;
    private double angle;
    
    public enum PowerUpType {
        SPEED, FIRE_RATE, SHIELD
    }
    
    public PowerUp(double x, double y) {
        this.x = x;
        this.y = y;
        this.speed = 3;
        this.angle = 0;
        
        PowerUpType[] types = PowerUpType.values();
        this.type = types[new Random().nextInt(types.length)];
        
        switch (type) {
            case SPEED:
                color = Color.BLUE;
                break;
            case FIRE_RATE:
                color = Color.GREEN;
                break;
            case SHIELD:
                color = Color.CYAN;
                break;
        }
    }
    
    public void update() {
        y += speed;
        angle += 0.1;
    }
    
    public void draw(Graphics2D g2d) {
        Graphics2D g2 = (Graphics2D) g2d.create();
        g2.translate(x, y);
        g2.rotate(angle);
        
        g2.setColor(new Color(color.getRed(), color.getGreen(), 
                             color.getBlue(), 100));
        g2.fillOval(-12, -12, 24, 24);
        
        g2.setColor(color);
        g2.setStroke(new BasicStroke(3));
        g2.drawOval(-8, -8, 16, 16);
        
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(2));
        switch (type) {
            case SPEED:
                g2.drawLine(-4, 0, 4, 0);
                g2.drawLine(2, -2, 4, 0);
                g2.drawLine(2, 2, 4, 0);
                break;
            case FIRE_RATE:
                g2.drawLine(0, -6, 0, 6);
                g2.drawLine(-4, -3, 4, 3);
                g2.drawLine(-4, 3, 4, -3);
                break;
            case SHIELD:
                g2.drawOval(-4, -4, 8, 8);
                g2.drawLine(-2, -2, 2, 2);
                g2.drawLine(-2, 2, 2, -2);
                break;
        }
        
        g2.dispose();
    }
    
    public Rectangle getBounds() {
        return new Rectangle((int)x - 8, (int)y - 8, 16, 16);
    }
    
    public double getX() { return x; }
    public double getY() { return y; }
    public PowerUpType getType() { return type; }
}
