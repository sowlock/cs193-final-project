package tetris;

import javax.swing.SwingUtilities;
import tetris.ui.GameFrame;

public class Main {
    public static void main(String[] args) {
        // Start on Swing's event thread so construction and later UI updates
        // use the same thread as keyboard actions and the gravity timer.
        SwingUtilities.invokeLater(() -> {
            GameFrame frame = new GameFrame();
            frame.setVisible(true);
        });
    }
}
