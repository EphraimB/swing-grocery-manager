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
    private int mealId;
    private final Map<DayOfWeek, List<Recipe>> recipes;

    /**
     * Constructor
     *
     * @param id The meal plan id
     * @param meal The meal name
     */
    public MealPlan(int id, int recipeId, int mealId) {
        this.id = id;
        this.recipeId = recipeId;
        this.mealId = mealId;

        // Sets recipes field to a new EnumMap with the days of the week
        this.recipes = new EnumMap<>(DayOfWeek.class);

        // Loops through the days of the week
        for (DayOfWeek day : DayOfWeek.values()) {
            // Adds an ArrayList to each day of the week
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

    public int getMealId() {
        return mealId;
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

    public void setMealId(int mealId) {
        this.mealId = mealId;
    }

    public void setRecipe(DayOfWeek day, Recipe recipe) {
        recipes.get(day).add(recipe);
    }
}
