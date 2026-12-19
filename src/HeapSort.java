
import java.util.List;

public class HeapSort {

    public static void sort(List<RetailRecord> records) {

        int n = records.size();

        // Build a Max Heap
        for (int i = n / 2 - 1; i >= 0; i--) {

            heapify(records, n, i);
        }

        // Extract elements from the heap
        for (int i = n - 1; i > 0; i--) {

            // Move the largest record to the end
            RetailRecord temp = records.get(0);

            records.set(0, records.get(i));
            records.set(i, temp);

            // Restore the Max Heap
            heapify(records, i, 0);
        }
    }

    private static void heapify(
            List<RetailRecord> records,
            int n,
            int root) {

        int largest = root;

        int left = 2 * root + 1;
        int right = 2 * root + 2;

        // Check left child
        if (left < n &&
                records.get(left).getQuantity()
                > records.get(largest).getQuantity()) {

            largest = left;
        }

        // Check right child
        if (right < n &&
                records.get(right).getQuantity()
                > records.get(largest).getQuantity()) {

            largest = right;
        }

        // If the largest is not the root, swap and continue
        if (largest != root) {

            RetailRecord temp = records.get(root);

            records.set(root, records.get(largest));
            records.set(largest, temp);

            heapify(records, n, largest);
        }
    }
}
