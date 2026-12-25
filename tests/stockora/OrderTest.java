package stockora;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {

    @Test
    void testCalculateTotalPrice() {
        Product burger = new Product("Classic Burger", 8.50);
        Product fries = new Product("Fries", 3.00);

        Order order = new Order();

        order.addProduct(burger, null, 2);
        order.addProduct(fries, null, 1);

        assertEquals(20.00, order.getTotalPrice());
    }

    @Test
    void testValidateOrder() {
        Product burger = new Product("Classic Burger", 8.50);

        Ingredient bread = new Ingredient("Bread", "piece", 50, 10);
        Ingredient meat = new Ingredient("Meat", "piece", 30, 5);

        Recipe recipe = new Recipe(burger);
        recipe.addIngredient(bread, 1);
        recipe.addIngredient(meat, 1);

        Order order = new Order();
        order.addProduct(burger, recipe, 2);

        assertTrue(order.validate());
        assertEquals(48, bread.getStock());
        assertEquals(28, meat.getStock());
        assertTrue(order.isValidated());
    }

    @Test
    void testOrderWithInsufficientStock() {
        Product burger = new Product("Classic Burger", 8.50);

        Ingredient bread = new Ingredient("Bread", "piece", 50, 10);
        Ingredient meat = new Ingredient("Meat", "piece", 1, 5);

        Recipe recipe = new Recipe(burger);
        recipe.addIngredient(bread, 1);
        recipe.addIngredient(meat, 1);

        Order order = new Order();
        order.addProduct(burger, recipe, 2);

        assertFalse(order.validate());
        assertEquals(50, bread.getStock());
        assertEquals(1, meat.getStock());
        assertFalse(order.isValidated());
    }


    @Test
    void testOrderWithSharedIngredientAndInsufficientStock() {
        Ingredient cheese = new Ingredient("Cheese", "g", 5, 1);

        Product burger = new Product("Burger", 8.50);
        Product sandwich = new Product("Sandwich", 6.00);

        Recipe burgerRecipe = new Recipe(burger);
        burgerRecipe.addIngredient(cheese, 4);

        Recipe sandwichRecipe = new Recipe(sandwich);
        sandwichRecipe.addIngredient(cheese, 4);

        Order order = new Order();
        order.addProduct(burger, burgerRecipe, 1);
        order.addProduct(sandwich, sandwichRecipe, 1);

        assertFalse(order.validate());
        assertEquals(5, cheese.getStock());
        assertFalse(order.isValidated());
    }

    @Test
    void testOrderWithSharedIngredientAndSufficientStock() {
        Ingredient cheese = new Ingredient("Cheese", "g", 10, 1);

        Product burger = new Product("Burger", 8.50);
        Product sandwich = new Product("Sandwich", 6.00);

        Recipe burgerRecipe = new Recipe(burger);
        burgerRecipe.addIngredient(cheese, 4);

        Recipe sandwichRecipe = new Recipe(sandwich);
        sandwichRecipe.addIngredient(cheese, 4);

        Order order = new Order();
        order.addProduct(burger, burgerRecipe, 1);
        order.addProduct(sandwich, sandwichRecipe, 1);

        assertTrue(order.validate());
        assertEquals(2, cheese.getStock());
        assertTrue(order.isValidated());
    }
}   
