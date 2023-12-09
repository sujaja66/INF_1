import javax.swing.SwingUtilities;

import gui.Window;

public class Chess {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Window window = new Window();
        });
    }
}
