package stockora;

import java.util.ArrayList;

public class InventoryManager {

    private ArrayList<Ingredient> ingredients;
    private ArrayList<WasteRecord> wasteRecords;
    private ArrayList<StockDelivery> deliveries;

    public InventoryManager() {
        ingredients = new ArrayList<>();
        wasteRecords = new ArrayList<>();
        deliveries = new ArrayList<>();
    }

    public void addIngredient(Ingredient ingredient) {
        if (ingredient != null) {
            ingredients.add(ingredient);
        }
    }

    public boolean recordWaste(Ingredient ingredient, double quantity, String reason) {
        if (ingredient == null || reason == null || reason.isBlank()
                || quantity <= 0 || quantity > ingredient.getStock()
                || !ingredients.contains(ingredient)) {
            return false;
        }

        ingredient.removeStock(quantity);

        wasteRecords.add(new WasteRecord(ingredient, quantity, reason));

        return true;
    }

    public boolean receiveDelivery(Ingredient ingredient, Supplier supplier, double quantity) {
        if (ingredient == null || supplier == null || quantity <= 0
                || !ingredients.contains(ingredient)) {
            return false;
        }

        ingredient.addStock(quantity);

        deliveries.add(new StockDelivery(ingredient, supplier, quantity));

        return true;
    }

    public ArrayList<Ingredient> getLowStockIngredients() {
        ArrayList<Ingredient> lowStock = new ArrayList<>();

        for (Ingredient ingredient : ingredients) {
            if (ingredient.isLowStock()) {
                lowStock.add(ingredient);
            }
        }

        return lowStock;
    }

    public double getTotalWasteQuantity() {
        double total = 0;

        for (WasteRecord record : wasteRecords) {
            total += record.getQuantity();
        }

        return total;
    }

    public ArrayList<WasteRecord> getWasteRecords() {
        return wasteRecords;
    }

    public ArrayList<StockDelivery> getDeliveries() {
        return deliveries;
    }

    public ArrayList<Ingredient> getIngredients() {
        return ingredients;
    }
}
