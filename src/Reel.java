import java.util.Random;

/**
 * A single reel of the slot machine. Holds a list of possible symbols
 * and can be spun to produce a random symbol.
 */
public class Reel {
    private static final String[] SYMBOLS = {
        "\uD83C\uDF52", // cherry
        "\uD83C\uDF4B", // lemon
        "\uD83C\uDF49", // watermelon
        "\u2B50",        // star
        "\uD83D\uDD14", // bell
        "\uD83D\uDC8E"  // gem
    };

    private final Random random;
    private String currentSymbol;

    public Reel() {
        this(new Random());
    }

    public Reel(Random random) {
        this.random = random;
        this.currentSymbol = SYMBOLS[0];
    }

    public String spin() {
        int index = random.nextInt(SYMBOLS.length);
        currentSymbol = SYMBOLS[index];
        return currentSymbol;
    }

    public String getCurrentSymbol() {
        return currentSymbol;
    }

    public static String[] getSymbols() {
        return SYMBOLS.clone();
    }
}
