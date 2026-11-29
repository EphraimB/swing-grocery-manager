package model;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * MealPlanTableModel.java
 *
 * Author: Ephraim Becker
 *
 * The meal plan table model
 */
public class MealPlanTableModel extends AbstractTableModel {

    int id = 1;

    // Initialize the column names for the table
    private final String[] columnNames = {
        "id", "Meal ID", "Recipe ID", "Meal", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"
    };

    // Initialize the meal plans ArrayList
    private final List<MealPlan> mealPlans = new ArrayList<>();

    /**
     * Constructor
     *
     * @param mealPlans The list of meal plans to copy
     */
    public MealPlanTableModel(List<MealPlan> mealPlans) {
        this.mealPlans.addAll(mealPlans);
    }

    @Override
    public int getRowCount() {
        return mealPlans.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        // Returns the column names
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int row, int col) {
        // Gets the row of the meal plan
        MealPlan mealPlanModel = mealPlans.get(row);

        // Returns the correct column accordingly
        return switch (col) {
            case 0 ->
                mealPlanModel.getId();
            case 1 ->
                mealPlanModel.getMeal().getId();
            case 2 ->
                mealPlanModel.getRecipeId();
            case 3 ->
                mealPlanModel.getMeal().getName();
            case 4 ->
                mealPlanModel.getRecipes(DayOfWeek.SUNDAY);
            case 5 ->
                mealPlanModel.getRecipes(DayOfWeek.MONDAY);
            case 6 ->
                mealPlanModel.getRecipes(DayOfWeek.TUESDAY);
            case 7 ->
                mealPlanModel.getRecipes(DayOfWeek.WEDNESDAY);
            case 8 ->
                mealPlanModel.getRecipes(DayOfWeek.THURSDAY);
            case 9 ->
                mealPlanModel.getRecipes(DayOfWeek.FRIDAY);
            case 10 ->
                mealPlanModel.getRecipes(DayOfWeek.SATURDAY);
            default ->
                null;
        };
    }

    // @Override
    // public void setValueAt(Object value, int row, int col) {
    //     // Gets the row of the meal plan
    //     MealPlan mealPlanModel = mealPlans.get(row);
    //     // Sets the values of the columns accordingly to the column value
    //     switch (col) {
    //         case 1 ->
    //             mealPlanModel.setMeal((Meals) value);
    //         case 2 ->
    //             mealPlanModel.setMeal((int) value).setId(value);
    //         case 3 ->
    //             mealPlanModel.setRecipe(DayOfWeek.SUNDAY, (Recipe) value);
    //         case 4 ->
    //             mealPlanModel.setRecipe(DayOfWeek.MONDAY, (Recipe) value);
    //         case 5 ->
    //             mealPlanModel.setRecipe(DayOfWeek.TUESDAY, (Recipe) value);
    //         case 6 ->
    //             mealPlanModel.setRecipe(DayOfWeek.WEDNESDAY, (Recipe) value);
    //         case 7 ->
    //             mealPlanModel.setRecipe(DayOfWeek.THURSDAY, (Recipe) value);
    //         case 8 ->
    //             mealPlanModel.setRecipe(DayOfWeek.FRIDAY, (Recipe) value);
    //         case 9 ->
    //             mealPlanModel.setRecipe(DayOfWeek.SATURDAY, (Recipe) value);
    //     }
    //     // Updates the table cells
    //     fireTableCellUpdated(row, col);
    // }
    @Override
    public Class<?> getColumnClass(int column) {
        return switch (column) {
            case 0 ->
                Integer.class;
            case 1 ->
                Integer.class;
            case 2 ->
                Integer.class;
            case 3 ->
                String.class;
            case 4 ->
                List.class;
            case 5 ->
                List.class;
            case 6 ->
                List.class;
            case 7 ->
                List.class;
            case 8 ->
                List.class;
            case 9 ->
                List.class;
            case 10 ->
                List.class;
            default ->
                Object.class;
        };
    }

    public MealPlan getMealPlanByMealId(int id) {
        System.out.println("Test");

        // Search your meal plan list
        for (MealPlan mealPlan : mealPlans) {
            System.out.println("Available meal ID: " + mealPlan.getMeal().getId());

            if (mealPlan.getMeal().getId() == id) {
                return mealPlan;
            }
        }

        return null;
    }

    /**
     * Adds a meal plan to the model
     *
     * @param mealPlan The meal plan model
     */
    public void addToMealPlan(MealPlan mealPlan) {
        // Sets the id to be auto incrementing
        mealPlan.setId(id++);

        // Adds the meal plan to the mealPlan ArrayList
        mealPlans.add(mealPlan);
    }

    /**
     * Removes the meal plan at the id
     *
     * @param id The id to remove the ingredient
     */
    public void removeMealPlan(int id) {
        // Removes the meal plans at the id
        mealPlans.removeIf(mealPlan -> mealPlan.getId() == id);
    }
}
