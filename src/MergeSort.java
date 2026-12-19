
import java.util.List;

public class MergeSort {

    public static void sort(List<RetailRecord> records) {

        int n = records.size();

        RetailRecord[] temp = new RetailRecord[n];

        mergeSort(records, temp, 0, n - 1);
    }

    private static void mergeSort(
            List<RetailRecord> records,
            RetailRecord[] temp,
            int left,
            int right) {

        if (left < right) {

            int middle = left + (right - left) / 2;

            // Divide the list into two halves
            mergeSort(records, temp, left, middle);
            mergeSort(records, temp, middle + 1, right);

            // Merge the two sorted halves
            merge(records, temp, left, middle, right);
        }
    }

    private static void merge(
            List<RetailRecord> records,
            RetailRecord[] temp,
            int left,
            int middle,
            int right) {

        int i = left;
        int j = middle + 1;
        int k = left;

        // Compare records from both halves
        while (i <= middle && j <= right) {

            if (records.get(i).getQuantity()
                    <= records.get(j).getQuantity()) {

                temp[k] = records.get(i);
                i++;

            } else {

                temp[k] = records.get(j);
                j++;
            }

            k++;
        }

        // Copy remaining records from the left half
        while (i <= middle) {

            temp[k] = records.get(i);

            i++;
            k++;
        }

        // Copy remaining records from the right half
        while (j <= right) {

            temp[k] = records.get(j);

            j++;
            k++;
        }

        // Copy merged records back into the original list
        for (int index = left; index <= right; index++) {

            records.set(index, temp[index]);
        }
    }
}
