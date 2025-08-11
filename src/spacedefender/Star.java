package spacedefender;

import java.awt.*;

/**
 * Clase que representa las estrellas del fondo
 * Crea un efecto de movimiento paraláctico
 */
public class Star {
    private int x, y;
    private int speed;
    private int size;
    private Color color;
    
    public Star(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.size = speed;
        
        int brightness = 100 + speed * 50;
        brightness = Math.min(255, brightness);
        color = new Color(brightness, brightness, brightness);
    }
    
    public void update() {
        y += speed;
    }
    
    public void reset(int newX, int newY) {
        this.x = newX;
        this.y = newY;
    }
    
    public void draw(Graphics2D g2d) {
        g2d.setColor(color);
        g2d.fillOval(x, y, size, size);
    }
    
    public int getX() { return x; }
    public int getY() { return y; }
    public int getSize() { return size; }
}
