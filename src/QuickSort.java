
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class QuickSort {

    public static void sort(List<RetailRecord> records) {

        quickSort(records, 0, records.size() - 1);
    }

    private static void quickSort(
            List<RetailRecord> records,
            int low,
            int high) {

        while (low < high) {

            // Select a random pivot
            int randomIndex = ThreadLocalRandom.current()
                    .nextInt(low, high + 1);

            int pivot = records.get(randomIndex).getQuantity();

            // Move the selected pivot to the end
            swap(records, randomIndex, high);

            int less = low;
            int current = low;
            int greater = high;

            // Three-way partitioning
            while (current <= greater) {

                int quantity =
                        records.get(current).getQuantity();

                if (quantity < pivot) {

                    swap(records, less, current);
                    less++;
                    current++;

                } else if (quantity > pivot) {

                    swap(records, current, greater);
                    greater--;

                } else {

                    current++;
                }
            }

            // Process the smaller partition recursively
            // and the larger partition using the loop.
            if (less - low < high - greater) {

                quickSort(records, low, less - 1);
                low = greater + 1;

            } else {

                quickSort(records, greater + 1, high);
                high = less - 1;
            }
        }
    }

    private static void swap(
            List<RetailRecord> records,
            int i,
            int j) {

        RetailRecord temp = records.get(i);

        records.set(i, records.get(j));
        records.set(j, temp);
    }
}
