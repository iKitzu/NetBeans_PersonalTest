package spacedefender;

import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/**
 * Clase que maneja los efectos de explosión
 * Crea partículas animadas para mayor realismo
 */
public class Explosion {
    private double x, y;
    private List<Particle> particles;
    private int duration;
    private int maxDuration;
    private Random random;
    
    public Explosion(double x, double y) {
        this.x = x;
        this.y = y;
        this.duration = 0;
        this.maxDuration = 30;
        this.particles = new ArrayList<>();
        this.random = new Random();
        
        createParticles();
    }
    
    private void createParticles() {
        for (int i = 0; i < 15; i++) {
            double angle = random.nextDouble() * Math.PI * 2;
            double speed = random.nextDouble() * 5 + 2;
            Color color = random.nextBoolean() ? Color.ORANGE : Color.YELLOW;
            if (random.nextInt(3) == 0) color = Color.RED;
            
            particles.add(new Particle(x + 15, y + 15, 
                                     Math.cos(angle) * speed, 
                                     Math.sin(angle) * speed, 
                                     color));
        }
    }
    
    public void update() {
        duration++;
        
        Iterator<Particle> it = particles.iterator();
        while (it.hasNext()) {
            Particle p = it.next();
            p.update();
            if (p.isDead()) {
                it.remove();
            }
        }
    }
    
    public void draw(Graphics2D g2d) {
        for (Particle p : particles) {
            p.draw(g2d);
        }
    }
    
    public boolean isFinished() {
        return duration >= maxDuration && particles.isEmpty();
    }
    
    private class Particle {
        private double x, y, vx, vy;
        private Color color;
        private int life;
        private int maxLife;
        
        public Particle(double x, double y, double vx, double vy, Color color) {
            this.x = x;
            this.y = y;
            this.vx = vx;
            this.vy = vy;
            this.color = color;
            this.life = 0;
            this.maxLife = 20 + random.nextInt(10);
        }
        
        public void update() {
            x += vx;
            y += vy;
            vy += 0.2; 
            vx *= 0.98; 
            life++;
        }
        
        public void draw(Graphics2D g2d) {
            float alpha = 1.0f - (float)life / maxLife;
            Color drawColor = new Color(color.getRed(), color.getGreen(), 
                                      color.getBlue(), (int)(alpha * 255));
            g2d.setColor(drawColor);
            
            int size = Math.max(1, 6 - life / 3);
            g2d.fillOval((int)x, (int)y, size, size);
        }
        
        public boolean isDead() {
            return life >= maxLife;
        }
    }
}
