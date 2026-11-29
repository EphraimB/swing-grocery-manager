package model;

import java.util.List;
import javax.swing.table.AbstractTableModel;

public class MealPlanTableModel extends AbstractTableModel {

    // Initialize the column names for the table
    private final String[] columnNames = {
        "id", "Meal", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"
    };

    public MealPlanTableModel(List<MealPlan> mealPlans) {

    }
}
