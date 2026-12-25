package stockora;

import java.util.ArrayList;

public class Order {

    private ArrayList<OrderItem> items;
    private boolean validated;

    public Order() {
        this.items = new ArrayList<>();
        this.validated = false;
    }

    public void addProduct(Product product, Recipe recipe, int quantity) {
        if (!validated && quantity > 0) {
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
        if (validated || items.isEmpty()) {
            return false;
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

        validated = true;
        return true;
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public boolean isValidated() {
        return validated;
    }
}
