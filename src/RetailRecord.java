
public class RetailRecord {

    private int quantity;
    private String originalLine;

    public RetailRecord(int quantity, String originalLine) {
        this.quantity = quantity;
        this.originalLine = originalLine;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getOriginalLine() {
        return originalLine;
    }
}
