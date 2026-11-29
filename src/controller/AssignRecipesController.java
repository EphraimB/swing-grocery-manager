package controller;

import javax.swing.JButton;

import model.MealPlanTableModel;

public class AssignRecipesController {

    public AssignRecipesController(JButton addToMealPlanButton, MealPlanTableModel mealPlanTableModel) {
        addToMealPlanButton.addActionListener(e -> {
            addToMealPlan(mealPlanTableModel);
        });

    }

    public void addToMealPlan(MealPlanTableModel mealPlanTableModel) {
        mealPlanTableModel.get
    }
}
