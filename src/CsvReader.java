
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {

    public static List<RetailRecord> readDataset(Path filePath)
            throws IOException {

        List<RetailRecord> records = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(
                filePath, Charset.forName("windows-1252"))) {

            String line;

            // Skip the header
            reader.readLine();

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                List<String> columns = parseCSVLine(line);

                // Quantity is column number 4 (index 3)
                if (columns.size() <= 3) {
                    throw new IOException("Invalid CSV record: " + line);
                }

                try {
                    int quantity = Integer.parseInt(
                            columns.get(3).trim());

                    records.add(new RetailRecord(quantity, line));

                } catch (NumberFormatException e) {
                    throw new IOException(
                            "Invalid Quantity value: " + columns.get(3), e);
                }
            }
        }

        return records;
    }

    // Handles commas inside quoted CSV fields
    private static List<String> parseCSVLine(String line) {

        List<String> columns = new ArrayList<>();
        StringBuilder field = new StringBuilder();

        boolean insideQuotes = false;

        for (int i = 0; i < line.length(); i++) {

            char ch = line.charAt(i);

            if (ch == '"') {

                if (insideQuotes && i + 1 < line.length()
                        && line.charAt(i + 1) == '"') {

                    field.append('"');
                    i++;

                } else {
                    insideQuotes = !insideQuotes;
                }

            } else if (ch == ',' && !insideQuotes) {

                columns.add(field.toString());
                field.setLength(0);

            } else {
                field.append(ch);
            }
        }

        columns.add(field.toString());

        return columns;
    }
}
