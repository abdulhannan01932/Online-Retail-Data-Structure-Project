
import java.util.List;

public class InsertionSort {

    public static void sort(List<RetailRecord> records) {

        int n = records.size();

        for (int i = 1; i < n; i++) {

            // Store the current record
            RetailRecord key = records.get(i);

            int j = i - 1;

            // Move larger records one position to the right
            while (j >= 0 &&
                    records.get(j).getQuantity()
                    > key.getQuantity()) {

                records.set(j + 1, records.get(j));

                j--;
            }

            // Insert the key into its correct position
            records.set(j + 1, key);
        }
    }
}
