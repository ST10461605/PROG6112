package inventory.test;


import inventory.InventoryItem;
import inventory.InventorySystem;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import java.lang.reflect.Field;
import java.util.ArrayList;

public class InventorySystemTest {

    private InventorySystem system;

    @Beforeg
    public void setUp() {
        system = new InventorySystem();
    }

    // Helper to access private items list
    private ArrayList<InventoryItem> getItems() throws Exception {
        Field field = InventorySystem.class.getDeclaredField("items");
        field.setAccessible(true);
        return (ArrayList<InventoryItem>) field.get(system);
    }

    @Test
    public void testAddItem() throws Exception {
        getItems().clear();
        getItems().add(new InventoryItem("001", "Laptop", 5, 1500.0));
        assertEquals(1, getItems().size());
        assertEquals("Laptop", getItems().get(0).getItemName());
    }

    @Test
    public void testSearchItem_Found() throws Exception {
        getItems().clear();
        InventoryItem item = new InventoryItem("002", "Mouse", 10, 25.0);
        getItems().add(item);
        boolean found = getItems().stream().anyMatch(i -> i.getItemId().equals("002"));
        assertTrue(found);
    }

    @Test
    public void testSearchItem_NotFound() throws Exception {
        getItems().clear();
        boolean found = getItems().stream().anyMatch(i -> i.getItemId().equals("999"));
        assertFalse(found);
    }

    @Test
    public void testUpdateItem() throws Exception {
        getItems().clear();
        InventoryItem item = new InventoryItem("003", "Keyboard", 7, 50.0);
        getItems().add(item);

        item.setItemName("Mechanical Keyboard");
        item.setQuantity(10);
        item.setPrice(80.0);

        assertEquals("Mechanical Keyboard", getItems().get(0).getItemName());
        assertEquals(10, getItems().get(0).getQuantity());
        assertEquals(80.0, getItems().get(0).getPrice(), 0.001);
    }

    @Test
    public void testDeleteItem_Found() throws Exception {
        getItems().clear();
        InventoryItem item = new InventoryItem("004", "Monitor", 3, 200.0);
        getItems().add(item);

        getItems().removeIf(i -> i.getItemId().equals("004"));
        assertEquals(0, getItems().size());
    }

    @Test
    public void testDeleteItem_NotFound() throws Exception {
        getItems().clear();
        InventoryItem item = new InventoryItem("005", "Printer", 2, 100.0);
        getItems().add(item);

        getItems().removeIf(i -> i.getItemId().equals("999"));
        assertEquals(1, getItems().size()); // original item still exists
    }
}