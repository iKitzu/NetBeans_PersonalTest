package spacedefender;

import javax.swing.SwingUtilities;

/**
 * Main pa ejecutar
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GameFrame();
        });
    }
}
