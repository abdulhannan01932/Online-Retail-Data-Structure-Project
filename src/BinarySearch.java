
import java.util.List;

public class BinarySearch {

    public static int search(
            List<RetailRecord> records,
            int target) {

        int low = 0;
        int high = records.size() - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            int quantity =
                    records.get(mid).getQuantity();

            if (quantity == target) {

                return mid;

            } else if (quantity < target) {

                // Search the right half
                low = mid + 1;

            } else {

                // Search the left half
                high = mid - 1;
            }
        }

        return -1;
    }
}
