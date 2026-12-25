package stockora;

import java.time.LocalDateTime;

public class WasteRecord {

    private Ingredient ingredient;
    private double quantity;
    private String reason;
    private LocalDateTime date;

    public WasteRecord(Ingredient ingredient, double quantity, String reason) {
        this.ingredient = ingredient;
        this.quantity = quantity;
        this.reason = reason;
        this.date = LocalDateTime.now();
    }

    public Ingredient getIngredient() {
        return ingredient;
    }

    public double getQuantity() {
        return quantity;
    }

    public String getReason() {
        return reason;
    }

    public LocalDateTime getDate() {
        return date;
    }
}
