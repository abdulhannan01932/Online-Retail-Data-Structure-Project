
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;

public class ValidateResults {

    private static final String[] FILES = {
        "BubbleSorted.csv",
        "SelectionSorted.csv",
        "InsertionSorted.csv",
        "MergeSorted.csv",
        "QuickSorted.csv",
        "HeapSorted.csv"
    };

    private static final String OUTPUT_FOLDER = "Output";
    private static final int EXPECTED_RECORDS = 541909;

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("       SORTING FILE VALIDATION");
        System.out.println("======================================");

        for (String fileName : FILES) {

            Path filePath = Path.of(OUTPUT_FOLDER, fileName);

            System.out.println("\nChecking: " + fileName);

            try {
                validateFile(filePath);
            } catch (IOException | NumberFormatException e) {
                System.out.println("Validation Error: " + e.getMessage());
            }
        }

        System.out.println("\n======================================");
        System.out.println("       VALIDATION FINISHED");
        System.out.println("======================================");
    }

    private static void validateFile(Path filePath) throws IOException {

        if (!Files.exists(filePath)) {
            System.out.println("FAIL: File does not exist!");
            return;
        }

        int recordCount = 0;
        int previousQuantity = Integer.MIN_VALUE;
        boolean sorted = true;

        try (BufferedReader reader = Files.newBufferedReader(
                filePath, Charset.forName("windows-1252"))) {

            String line = reader.readLine(); // Skip CSV header

            if (line == null) {
                System.out.println("FAIL: File is empty!");
                return;
            }

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] columns = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);

                if (columns.length <= 3) {
                    throw new IOException("Invalid CSV row at record "
                            + (recordCount + 1));
                }

                int quantity = Integer.parseInt(columns[3].trim());

                if (recordCount > 0 && quantity < previousQuantity) {
                    sorted = false;
                }

                previousQuantity = quantity;
                recordCount++;
            }
        }

        System.out.println("Total Records: " + recordCount);

        if (recordCount == EXPECTED_RECORDS && sorted) {
            System.out.println("Sorted: YES");
            System.out.println("Record Count: CORRECT");
            System.out.println("RESULT: PASS");
        } else {
            System.out.println("Sorted: " + (sorted ? "YES" : "NO"));
            System.out.println("Record Count: "
                    + (recordCount == EXPECTED_RECORDS ? "CORRECT" : "INCORRECT"));
            System.out.println("RESULT: FAIL");
        }
    }
}
