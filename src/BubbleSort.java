import java.util.List;

public class BubbleSort {

    public static void sort(List<RetailRecord > records) {

        int n = records.size();

        for (int i = 0; i < n - 1; i++) {

            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {

                if (records.get(j).getQuantity()
                        > records.get(j + 1).getQuantity()) {

                    RetailRecord temp = records.get(j);

                    records.set(j, records.get(j + 1));
                    records.set(j + 1, temp);

                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }
}