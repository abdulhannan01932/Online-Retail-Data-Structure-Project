
import java.util.List;

public class SelectionSort {

    public static void sort(List<RetailRecord> records) {

        int n = records.size();

        for (int i = 0; i < n - 1; i++) {

            // Assume the current position has the minimum value
            int minIndex = i;

            // Find the smallest Quantity in the remaining records
            for (int j = i + 1; j < n; j++) {

                if (records.get(j).getQuantity()
                        < records.get(minIndex).getQuantity()) {

                    minIndex = j;
                }
            }

            // Swap the complete records
            if (minIndex != i) {

                RetailRecord temp = records.get(i);

                records.set(i, records.get(minIndex));
                records.set(minIndex, temp);
            }
        }
    }
}
