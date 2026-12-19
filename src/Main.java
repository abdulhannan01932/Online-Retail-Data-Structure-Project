
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Path inputFile =
                Paths.get("Dataset", "Online_Retail.csv");

        System.out.println("======================================");
        System.out.println("       BINARY SEARCH TREE");
        System.out.println("======================================");

        try (Scanner scanner = new Scanner(System.in)) {

            // Load the original dataset
            System.out.println("\nLoading dataset...");

            List<RetailRecord> records =
                    CsvReader.readDataset(inputFile);

            System.out.println(
                    "Total Records: " + records.size());

            // Build the Binary Search Tree
            System.out.println("\nBuilding Binary Search Tree...");

            BinarySearchTree bst = new BinarySearchTree();

            long buildStartTime = System.nanoTime();

            for (RetailRecord record : records) {

                bst.insert(record.getQuantity());
            }

            long buildEndTime = System.nanoTime();

            double buildTime =
                    (buildEndTime - buildStartTime)
                    / 1_000_000_000.0;

            System.out.println("BST created successfully!");

            // Ask for search value
            System.out.print("\nEnter Quantity to search: ");

            int target = scanner.nextInt();

            // Measure BST search time separately
            long searchStartTime = System.nanoTime();

            int count = bst.search(target);

            long searchEndTime = System.nanoTime();

            double searchTime =
                    (searchEndTime - searchStartTime)
                    / 1_000_000_000.0;

            // Display results
            System.out.println("\n========== BST RESULTS ==========");

            System.out.println("Algorithm: Binary Search Tree");

            System.out.println(
                    "Total Records: " + records.size());

            System.out.println(
                    "Search Quantity: " + target);

            if (count > 0) {

                System.out.println("Result: Quantity Found!");

                System.out.println(
                        "Number of Matching Records: " + count);

            } else {

                System.out.println("Result: Quantity Not Found!");
            }

            System.out.printf(
                    "\nBST Construction Time: %.6f seconds%n",
                    buildTime);

            System.out.printf(
                    "BST Search Time: %.9f seconds%n",
                    searchTime);

            System.out.println(
                    "\nBinary Search Tree completed successfully!");

        } catch (IOException e) {

            System.out.println("ERROR: " + e.getMessage());
            e.printStackTrace();

        } catch (java.util.InputMismatchException e) {

            System.out.println(
                    "ERROR: Please enter an integer Quantity.");
        }
    }
}
