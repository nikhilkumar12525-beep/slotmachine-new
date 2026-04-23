/**
 * Immutable record of a single spin outcome.
 */
public class SpinRecord {
    private final int spinNumber;
    private final String symbol1;
    private final String symbol2;
    private final String symbol3;
    private final int payout;

    public SpinRecord(int spinNumber, String symbol1, String symbol2, String symbol3, int payout) {
        this.spinNumber = spinNumber;
        this.symbol1 = symbol1;
        this.symbol2 = symbol2;
        this.symbol3 = symbol3;
        this.payout = payout;
    }

    public int getSpinNumber() {
        return spinNumber;
    }

    public String getSymbols() {
        return symbol1 + " " + symbol2 + " " + symbol3;
    }

    public String getFirstSymbol() {
        return symbol1;
    }

    public int getPayout() {
        return payout;
    }

    @Override
    public String toString() {
        return String.format("#%-3d  %s   payout=%+d", spinNumber, getSymbols(), payout);
    }
}
