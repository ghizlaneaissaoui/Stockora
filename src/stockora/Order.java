package stockora;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Order {

    private ArrayList<OrderItem> items;
    private OrderStatus status;
    private LocalDateTime createdAt;

    public Order() {
        this.items = new ArrayList<>();
        this.status = OrderStatus.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    public void addProduct(Product product, Recipe recipe, int quantity) {
        if (status == OrderStatus.PENDING && quantity > 0) {
            items.add(new OrderItem(product, recipe, quantity));
        }
    }

    public double getTotalPrice() {
        double total = 0;

        for (OrderItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }

    private double getRequiredQuantity(Ingredient ingredient) {
        double total = 0;

        for (OrderItem item : items) {
            for (RecipeIngredient recipeIngredient : item.getRecipe().getIngredients()) {
                if (recipeIngredient.getIngredient() == ingredient) {
                    total += recipeIngredient.getQuantity() * item.getQuantity();
                }
            }
        }

        return total;
    }

    public boolean validate() {
        if (status != OrderStatus.PENDING || items.isEmpty()) {
            return false;
        }

        for (OrderItem item : items) {
            if (item.getRecipe() == null) {
                return false;
            }
        }

        for (OrderItem item : items) {
            for (RecipeIngredient recipeIngredient : item.getRecipe().getIngredients()) {
                Ingredient ingredient = recipeIngredient.getIngredient();

                if (ingredient.getStock() < getRequiredQuantity(ingredient)) {
                    return false;
                }
            }
        }

        for (OrderItem item : items) {
            for (RecipeIngredient recipeIngredient : item.getRecipe().getIngredients()) {
                double required = recipeIngredient.getQuantity() * item.getQuantity();
                recipeIngredient.getIngredient().removeStock(required);
            }
        }

        status = OrderStatus.VALIDATED;
        return true;
    }

    public boolean cancel() {
        if (status == OrderStatus.CANCELLED) {
            return false;
        }

        if (status == OrderStatus.VALIDATED) {
            for (OrderItem item : items) {
                for (RecipeIngredient recipeIngredient : item.getRecipe().getIngredients()) {
                    double quantity = recipeIngredient.getQuantity() * item.getQuantity();
                    recipeIngredient.getIngredient().addStock(quantity);
                }
            }
        }

        status = OrderStatus.CANCELLED;
        return true;
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public boolean isValidated() {
        return status == OrderStatus.VALIDATED;
    }
}
