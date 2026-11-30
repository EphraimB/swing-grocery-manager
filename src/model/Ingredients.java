package model;

/**
 *
 * Ingredients.java
 *
 * Author: Ephraim Becker
 *
 * The ingredients model
 */
public class Ingredients {

    // Class fields
    private int id;
    private int recipeId;
    private Groceries ingredient;
    private double quantity;
    private Unit unit;

    /**
     * Constructor
     *
     * @param id The ingredient id
     * @param recipeId The recipe id
     * @param ingredient The ingredient
     * @param quantity The quantity
     * @param unit The unit
     */
    public Ingredients(int id, int recipeId, Groceries ingredient, double quantity, Unit unit) {
        this.id = id;
        this.recipeId = recipeId;
        this.ingredient = ingredient;
        this.quantity = quantity;
        this.unit = unit;
    }

    // Getters
    public int getId() {
        return id;
    }

    public int getRecipeId() {
        return recipeId;
    }

    public Groceries getIngredient() {
        return ingredient;
    }

    public double getQuantity() {
        return quantity;
    }

    public Unit getUnit() {
        return unit;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setRecipeId(int recipeId) {
        this.recipeId = recipeId;
    }

    public void setIngredient(Groceries ingredient) {
        this.ingredient = ingredient;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }
}
