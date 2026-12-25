package stockora;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InventoryManagerTest {

    @Test
    void testAddIngredient() {
        InventoryManager manager = new InventoryManager();
        Ingredient flour = new Ingredient("Flour", "kg", 20, 5);

        manager.addIngredient(flour);

        assertEquals(1, manager.getIngredients().size());
    }

    @Test
    void testRecordWaste() {
        InventoryManager manager = new InventoryManager();
        Ingredient meat = new Ingredient("Meat", "kg", 10, 2);

        manager.addIngredient(meat);

        assertTrue(manager.recordWaste(meat, 3, "Expired"));
        assertEquals(7, meat.getStock());
        assertEquals(3, manager.getTotalWasteQuantity());
        assertEquals(1, manager.getWasteRecords().size());
    }

    @Test
    void testCannotRecordTooMuchWaste() {
        InventoryManager manager = new InventoryManager();
        Ingredient meat = new Ingredient("Meat", "kg", 5, 1);

        manager.addIngredient(meat);

        assertFalse(manager.recordWaste(meat, 8, "Expired"));
        assertEquals(5, meat.getStock());
        assertEquals(0, manager.getTotalWasteQuantity());
    }

    @Test
    void testLowStockAlerts() {
        InventoryManager manager = new InventoryManager();

        Ingredient flour = new Ingredient("Flour", "kg", 2, 5);
        Ingredient sugar = new Ingredient("Sugar", "kg", 20, 5);

        manager.addIngredient(flour);
        manager.addIngredient(sugar);

        assertEquals(1, manager.getLowStockIngredients().size());
        assertEquals("Flour", manager.getLowStockIngredients().get(0).getName());
    }

    @Test
    void testReceiveDelivery() {
        InventoryManager manager = new InventoryManager();

        Ingredient flour = new Ingredient("Flour", "kg", 5, 3);
        Supplier supplier = new Supplier("Food Supply", "0600000000", "contact@food.fr");

        manager.addIngredient(flour);

        assertTrue(manager.receiveDelivery(flour, supplier, 20));
        assertEquals(25, flour.getStock());
        assertEquals(1, manager.getDeliveries().size());
        assertEquals("Food Supply",
                manager.getDeliveries().get(0).getSupplier().getName());
    }

    @Test
    void testCannotReceiveInvalidDelivery() {
        InventoryManager manager = new InventoryManager();

        Ingredient flour = new Ingredient("Flour", "kg", 5, 3);
        Supplier supplier = new Supplier("Food Supply", "0600000000", "contact@food.fr");

        manager.addIngredient(flour);

        assertFalse(manager.receiveDelivery(flour, supplier, -10));
        assertEquals(5, flour.getStock());
        assertEquals(0, manager.getDeliveries().size());
    }

    @Test
    void testIngredientNotInInventory() {
        InventoryManager manager = new InventoryManager();

        Ingredient flour = new Ingredient("Flour", "kg", 5, 3);

        assertFalse(manager.recordWaste(flour, 2, "Expired"));
    }
}
