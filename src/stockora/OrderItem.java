package stockora;

public class OrderItem {

    private Product product;
    private Recipe recipe;
    private int quantity;

    public OrderItem(Product product, Recipe recipe, int quantity) {
        this.product = product;
        this.recipe = recipe;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public Recipe getRecipe() {
        return recipe;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSubtotal() {
        return product.getPrice() * quantity;
    }
}
