package model;

public class Ingredients {

    private int id;
    private int recipeId;
    private String ingredient;
    private double quantity;
    private Unit unit;

    public Ingredients(int id, int recipeId, String ingredient, double quantity, Unit unit) {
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

    public String getIngredient() {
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

    public void setIngredient(String ingredient) {
        this.ingredient = ingredient;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }
}
