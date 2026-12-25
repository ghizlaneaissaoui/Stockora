package stockora;

import java.time.LocalDateTime;

public class StockDelivery {

    private Ingredient ingredient;
    private Supplier supplier;
    private double quantity;
    private LocalDateTime date;

    public StockDelivery(Ingredient ingredient, Supplier supplier, double quantity) {
        this.ingredient = ingredient;
        this.supplier = supplier;
        this.quantity = quantity;
        this.date = LocalDateTime.now();
    }

    public Ingredient getIngredient() {
        return ingredient;
    }

    public Supplier getSupplier() {
        return supplier;
    }

    public double getQuantity() {
        return quantity;
    }

    public LocalDateTime getDate() {
        return date;
    }
}
