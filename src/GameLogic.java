/**
 * Tracks the player's balance and computes payouts for a given spin result.
 *
 * Payout rules:
 *  - All three symbols match: win 10x the bet.
 *  - Exactly two symbols match: win 2x the bet.
 *  - Otherwise: lose the bet.
 */
public class GameLogic {
    private int balance;
    private final int bet;
    private int lastPayout;
    private int spinCount;
    private final SpinHistory history = new SpinHistory();

    public GameLogic(int startingBalance, int bet) {
        if (startingBalance < 0) {
            throw new IllegalArgumentException("Starting balance must be non-negative");
        }
        if (bet <= 0) {
            throw new IllegalArgumentException("Bet must be positive");
        }
        this.balance = startingBalance;
        this.bet = bet;
        this.lastPayout = 0;
        this.spinCount = 0;
    }

    public boolean canSpin() {
        return balance >= bet;
    }

    public int getBalance() {
        return balance;
    }

    public int getBet() {
        return bet;
    }

    public int getLastPayout() {
        return lastPayout;
    }

    public SpinHistory getHistory() {
        return history;
    }

    /**
     * Evaluates the three reel symbols and updates the balance.
     * Must only be called when {@link #canSpin()} returns true.
     *
     * @return the net payout for this spin (can be negative if the player lost)
     */
    public int evaluate(String s1, String s2, String s3) {
        balance -= bet;

        int winnings;
        if (s1.equals(s2) && s2.equals(s3)) {
            winnings = bet * 10;
        } else if (s1.equals(s2) || s2.equals(s3) || s1.equals(s3)) {
            winnings = bet * 2;
        } else {
            winnings = 0;
        }

        balance += winnings;
        lastPayout = winnings - bet;
        spinCount++;
        history.add(new SpinRecord(spinCount, s1, s2, s3, lastPayout));
        return lastPayout;
    }
}
