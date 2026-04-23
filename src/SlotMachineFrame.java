import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;

/**
 * Swing UI for the slot machine. Shows three reels, a status label,
 * Spin / Reset / Stats buttons, and a stats dialog that can sort the
 * spin history three different ways.
 */
public class SlotMachineFrame extends JFrame {
    private static final long serialVersionUID = 1L;
    private static final int STARTING_BALANCE = 100;
    private static final int BET = 10;

    private final Reel reel1 = new Reel();
    private final Reel reel2 = new Reel();
    private final Reel reel3 = new Reel();

    private GameLogic logic = new GameLogic(STARTING_BALANCE, BET);

    private final JLabel reelLabel1 = new JLabel("?", SwingConstants.CENTER);
    private final JLabel reelLabel2 = new JLabel("?", SwingConstants.CENTER);
    private final JLabel reelLabel3 = new JLabel("?", SwingConstants.CENTER);
    private final JLabel statusLabel = new JLabel(" ", SwingConstants.CENTER);
    private final JLabel balanceLabel = new JLabel("", SwingConstants.CENTER);
    private final JButton spinButton = new JButton("SPIN (-" + BET + ")");
    private final JButton resetButton = new JButton("RESET");
    private final JButton statsButton = new JButton("STATS");

    public SlotMachineFrame() {
        super("Java Slot Machine");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(520, 340));
        setLayout(new BorderLayout(10, 10));

        add(buildReelPanel(), BorderLayout.CENTER);
        add(buildInfoPanel(), BorderLayout.NORTH);
        add(buildButtonPanel(), BorderLayout.SOUTH);

        spinButton.addActionListener(e -> onSpin());
        resetButton.addActionListener(e -> onReset());
        statsButton.addActionListener(e -> onStats());

        updateLabels();
        pack();
        setLocationRelativeTo(null);
    }

    private JPanel buildReelPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 3, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        Font reelFont = new Font(Font.SANS_SERIF, Font.BOLD, 48);
        for (JLabel label : new JLabel[] {reelLabel1, reelLabel2, reelLabel3}) {
            label.setFont(reelFont);
            label.setOpaque(true);
            label.setBackground(Color.WHITE);
            label.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));
            panel.add(label);
        }
        return panel;
    }

    private JPanel buildInfoPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 1));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        balanceLabel.setFont(balanceLabel.getFont().deriveFont(Font.BOLD, 16f));
        statusLabel.setFont(statusLabel.getFont().deriveFont(Font.PLAIN, 14f));
        panel.add(balanceLabel);
        panel.add(statusLabel);
        return panel;
    }

    private JPanel buildButtonPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        panel.add(spinButton);
        panel.add(resetButton);
        panel.add(statsButton);
        return panel;
    }

    private void onSpin() {
        if (!logic.canSpin()) {
            statusLabel.setText("Not enough balance. Press RESET to play again.");
            spinButton.setEnabled(false);
            return;
        }

        String s1 = reel1.spin();
        String s2 = reel2.spin();
        String s3 = reel3.spin();

        reelLabel1.setText(s1);
        reelLabel2.setText(s2);
        reelLabel3.setText(s3);

        int net = logic.evaluate(s1, s2, s3);
        if (net > 0) {
            statusLabel.setText("You won " + net + "!");
        } else {
            statusLabel.setText("No win. Lost " + BET + ".");
        }

        updateLabels();

        if (!logic.canSpin()) {
            spinButton.setEnabled(false);
            JOptionPane.showMessageDialog(this,
                "You're out of credits! Press RESET to play again.",
                "Game Over",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void onReset() {
        logic = new GameLogic(STARTING_BALANCE, BET);
        reelLabel1.setText("?");
        reelLabel2.setText("?");
        reelLabel3.setText("?");
        statusLabel.setText("New game. Good luck!");
        spinButton.setEnabled(true);
        updateLabels();
    }

    private void onStats() {
        SpinHistory history = logic.getHistory();
        if (history.size() == 0) {
            JOptionPane.showMessageDialog(this,
                "No spins yet. Press SPIN first.",
                "Stats",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String[] sortOptions = {
            "Payout (desc)  -  bubble sort",
            "Spin # (asc)    -  selection sort",
            "First symbol   -  insertion sort"
        };

        JComboBox<String> sortPicker = new JComboBox<>(sortOptions);
        JTextArea textArea = new JTextArea(12, 30);
        textArea.setEditable(false);
        textArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));

        Runnable refresh = () -> {
            List<SpinRecord> sorted;
            switch (sortPicker.getSelectedIndex()) {
                case 0: sorted = history.sortByPayoutDescending();    break;
                case 1: sorted = history.sortBySpinNumberAscending(); break;
                default: sorted = history.sortByFirstSymbol();        break;
            }
            StringBuilder sb = new StringBuilder();
            for (SpinRecord r : sorted) {
                sb.append(r).append('\n');
            }
            textArea.setText(sb.toString());
            textArea.setCaretPosition(0);
        };

        sortPicker.addActionListener(e -> refresh.run());
        refresh.run();

        JPanel panel = new JPanel(new BorderLayout(6, 6));
        panel.add(new JLabel("Sort by:"), BorderLayout.NORTH);
        panel.add(sortPicker, BorderLayout.CENTER);
        panel.add(new JScrollPane(textArea), BorderLayout.SOUTH);

        JDialog dialog = new JDialog(this, "Spin History", true);
        dialog.setContentPane(panel);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void updateLabels() {
        balanceLabel.setText("Balance: " + logic.getBalance());
    }
}
