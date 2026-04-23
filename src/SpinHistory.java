import java.util.ArrayList;
import java.util.List;

/**
 * Stores the history of spins and exposes three hand-written sort
 * algorithms: bubble sort, selection sort, and insertion sort.
 *
 * Each sort returns a new list so the underlying history is never mutated.
 */
public class SpinHistory {
    private final List<SpinRecord> records = new ArrayList<>();

    public void add(SpinRecord record) {
        records.add(record);
    }

    public int size() {
        return records.size();
    }

    public List<SpinRecord> getRecords() {
        return new ArrayList<>(records);
    }

    /**
     * Bubble sort by payout, descending (biggest wins first).
     */
    public List<SpinRecord> sortByPayoutDescending() {
        List<SpinRecord> sorted = new ArrayList<>(records);
        int n = sorted.size();
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (sorted.get(j).getPayout() < sorted.get(j + 1).getPayout()) {
                    SpinRecord tmp = sorted.get(j);
                    sorted.set(j, sorted.get(j + 1));
                    sorted.set(j + 1, tmp);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        return sorted;
    }

    /**
     * Selection sort by spin number, ascending (chronological).
     */
    public List<SpinRecord> sortBySpinNumberAscending() {
        List<SpinRecord> sorted = new ArrayList<>(records);
        int n = sorted.size();
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (sorted.get(j).getSpinNumber() < sorted.get(minIndex).getSpinNumber()) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                SpinRecord tmp = sorted.get(i);
                sorted.set(i, sorted.get(minIndex));
                sorted.set(minIndex, tmp);
            }
        }
        return sorted;
    }

    /**
     * Insertion sort by the first reel's symbol, alphabetical (by Unicode).
     */
    public List<SpinRecord> sortByFirstSymbol() {
        List<SpinRecord> sorted = new ArrayList<>(records);
        for (int i = 1; i < sorted.size(); i++) {
            SpinRecord key = sorted.get(i);
            int j = i - 1;
            while (j >= 0 && sorted.get(j).getFirstSymbol().compareTo(key.getFirstSymbol()) > 0) {
                sorted.set(j + 1, sorted.get(j));
                j--;
            }
            sorted.set(j + 1, key);
        }
        return sorted;
    }
}
