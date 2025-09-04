package inventory;

import java.util.ArrayList;
import java.util.Scanner;

public class InventorySystem {
    private ArrayList<InventoryItem> items = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n=== Simple Inventory System ===");
            System.out.println("1. Add Item");
            System.out.println("2. Update Item");
            System.out.println("3. Delete Item");
            System.out.println("4. Search Item");
            System.out.println("5. Print Inventory Report");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1": addItem(); break;
                case "2": updateItem(); break;
                case "3": deleteItem(); break;
                case "4": searchItem(); break;
                case "5": printReport(); break;
                case "6": System.exit(0); break;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private void addItem() {
        System.out.print("Enter Item ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Item Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Quantity: ");
        int quantity = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Price: ");
        double price = Double.parseDouble(scanner.nextLine());

        items.add(new InventoryItem(id, name, quantity, price));
        System.out.println("Item added successfully!");
        pauseBeforeMenu();
    }

    private void updateItem() {
        System.out.print("Enter Item ID to update: ");
        String id = scanner.nextLine();
        for (InventoryItem item : items) {
            if (item.getItemId().equals(id)) {
                System.out.print("Enter new Item Name: ");
                item.setItemName(scanner.nextLine());
                System.out.print("Enter new Quantity: ");
                item.setQuantity(Integer.parseInt(scanner.nextLine()));
                System.out.print("Enter new Price: ");
                item.setPrice(Double.parseDouble(scanner.nextLine()));
                System.out.println("Item updated successfully!");
                pauseBeforeMenu();
                return;
            }
        }
        System.out.println("Item not found!");
        pauseBeforeMenu();
    }

    private void deleteItem() {
        System.out.print("Enter Item ID to delete: ");
        String id = scanner.nextLine();
        if (items.removeIf(item -> item.getItemId().equals(id))) {
            System.out.println("Item deleted successfully!");
        } else {
            System.out.println("Item not found!");
        }
        pauseBeforeMenu();
    }

    private void searchItem() {
        System.out.print("Enter Item ID to search: ");
        String id = scanner.nextLine();
        for (InventoryItem item : items) {
            if (item.getItemId().equals(id)) {
                System.out.println("Item Name: " + item.getItemName() +
                        ", Quantity: " + item.getQuantity() +
                        ", Price: " + item.getPrice());
                pauseBeforeMenu();
                return;
            }
        }
        System.out.println("Item not found!");
        pauseBeforeMenu();
    }

    private void printReport() {
        System.out.println("\n--- Inventory Report ---");
        if (items.isEmpty()) {
            System.out.println("No items in inventory!");
        } else {
            for (InventoryItem item : items) {
                System.out.println("ID: " + item.getItemId() +
                        ", Name: " + item.getItemName() +
                        ", Quantity: " + item.getQuantity() +
                        ", Price: " + item.getPrice());
            }
        }
        pauseBeforeMenu();
    }

    // Helper method to pause and return to menu
    private void pauseBeforeMenu() {
        System.out.println("\nEnter (1) to return to menu or any other key to exit:");
        String choice = scanner.nextLine();
        if (!choice.equals("1")) {
            System.out.println("Exiting application...");
            System.exit(0);
        }
    }
}
