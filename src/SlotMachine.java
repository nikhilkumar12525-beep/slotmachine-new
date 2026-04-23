import javax.swing.SwingUtilities;

/**
 * Entry point for the slot machine game.
 */
public class SlotMachine {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SlotMachineFrame frame = new SlotMachineFrame();
            frame.setVisible(true);
        });
    }
}
