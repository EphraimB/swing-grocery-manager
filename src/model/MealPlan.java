package model;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class MealPlan {

    private int id;
    private String meal;
    private Map<DayOfWeek, List<Recipe>> recipes;

    public MealPlan(int id, String meal) {
        this.id = id;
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

    public String getMeal() {
        return meal;
    }

    public List<Recipe> getRecipes(DayOfWeek day) {
        return recipes.get(day);
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setMeal(String meal) {
        this.meal = meal;
    }

    public void setRecipe(DayOfWeek day, Recipe recipe) {
        recipes.get(day).add(recipe);
    }
}
