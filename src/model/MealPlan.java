package model;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 *
 * MealPlan.java
 *
 * Author: Ephraim Becker
 *
 * The meal plan model
 */
public class MealPlan {

    // Class fields
    private int id = 1;
    private int recipeId;
    private Meals meal;
    private final Map<DayOfWeek, List<Recipe>> recipes;

    /**
     * Constructor
     *
     * @param meal The meal
     */
    public MealPlan(Meals meal) {
        this.meal = meal;
        this.recipes = new EnumMap<>(DayOfWeek.class);

        for (DayOfWeek day : DayOfWeek.values()) {
            this.recipes.put(day, new ArrayList<>());
        }
    }

    // Getters
    public int getId() {
        return id;
    }

    public int getRecipeId() {
        return recipeId;
    }

    public Meals getMeal() {
        return meal;
    }

    public List<Recipe> getRecipes(DayOfWeek day) {
        return recipes.get(day);
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setRecipeId(int recipeId) {
        this.recipeId = recipeId;
    }

    public void setMeal(Meals meal) {
        this.meal = meal;
    }

    public void setRecipe(DayOfWeek day, Recipe recipe) {
        recipes.get(day).add(recipe);
    }
}
