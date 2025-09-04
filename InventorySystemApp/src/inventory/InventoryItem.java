package inventory;

public class InventoryItem extends Item {
    private int quantity;
    private double price;

    public InventoryItem(String itemId, String itemName, int quantity, double price) {
        super(itemId, itemName);
        this.quantity = quantity;
        this.price = price;
    }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
