package controller;

import java.time.DayOfWeek;
import java.util.List;
import model.MealPlan;
import model.MealPlanTableModel;
import model.Recipe;
import model.RecipeListModel;
import view.AssignRecipesSplitPane;
import view.DaysSelectionPanel;

public class AssignRecipesController {

    public AssignRecipesController(
            AssignRecipesSplitPane assignRecipesSplitPane,
            DaysSelectionPanel daysSelectionPanel,
            MealPlanTableModel mealPlanTableModel,
            RecipeListModel recipeListModel
    ) {

        minimumRequirementsForButtonEnabled(assignRecipesSplitPane, daysSelectionPanel, mealPlanTableModel);

        daysSelectionPanel.getAddToMealPlanButton().addActionListener(e -> {
            addToMealPlan(mealPlanTableModel, assignRecipesSplitPane, daysSelectionPanel, recipeListModel);
        });

    }

    private void updateAddButtonState(
            AssignRecipesSplitPane assignRecipesSplitPane,
            DaysSelectionPanel daysSelectionPanel
    ) {
        boolean hasRecipe = assignRecipesSplitPane.getSelectedRecipeId() != -1;
        boolean hasMeal = assignRecipesSplitPane.getSelectedMealId() != -1;
        boolean hasDay = !daysSelectionPanel.getSelectedDays().isEmpty();

        daysSelectionPanel.getAddToMealPlanButton()
                .setEnabled(hasRecipe && hasMeal && hasDay);
    }

    private void minimumRequirementsForButtonEnabled(AssignRecipesSplitPane assignRecipesSplitPane, DaysSelectionPanel daysSelectionPanel, MealPlanTableModel mealPlanTableModel) {
        assignRecipesSplitPane.getRecipesList().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                updateAddButtonState(assignRecipesSplitPane, daysSelectionPanel);
            }
        });

        assignRecipesSplitPane.getMealsList().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                updateAddButtonState(assignRecipesSplitPane, daysSelectionPanel);
            }
        });

        daysSelectionPanel.getSundayCheckBox().addItemListener(e -> {
            updateAddButtonState(assignRecipesSplitPane, daysSelectionPanel);
        });

        daysSelectionPanel.getMondayCheckBox().addItemListener(e -> {
            updateAddButtonState(assignRecipesSplitPane, daysSelectionPanel);
        });

        daysSelectionPanel.getTuesdayCheckBox().addItemListener(e -> {
            updateAddButtonState(assignRecipesSplitPane, daysSelectionPanel);
        });

        daysSelectionPanel.getWednesdayCheckBox().addItemListener(e -> {
            updateAddButtonState(assignRecipesSplitPane, daysSelectionPanel);
        });

        daysSelectionPanel.getThursdayCheckBox().addItemListener(e -> {
            updateAddButtonState(assignRecipesSplitPane, daysSelectionPanel);
        });

        daysSelectionPanel.getFridayCheckBox().addItemListener(e -> {
            updateAddButtonState(assignRecipesSplitPane, daysSelectionPanel);
        });

        daysSelectionPanel.getSaturdayCheckBox().addItemListener(e -> {
            updateAddButtonState(assignRecipesSplitPane, daysSelectionPanel);
        });
    }

    public void addToMealPlan(
            MealPlanTableModel mealPlanTableModel,
            AssignRecipesSplitPane assignRecipesSplitPane,
            DaysSelectionPanel daysSelectionPanel,
            RecipeListModel recipeListModel
    ) {
        int selectedRecipeId = assignRecipesSplitPane.getSelectedRecipeId();
        int selectedMealId = assignRecipesSplitPane.getSelectedMealId();
        List<DayOfWeek> selectedDays = daysSelectionPanel.getSelectedDays();

        Recipe recipe = recipeListModel.getRecipeById(selectedRecipeId);
        System.out.println("Selected meal ID: " + selectedMealId);

        MealPlan mealPlan = mealPlanTableModel.getMealPlanByMealId(selectedMealId);

        if (mealPlan == null) {
            MealPlan newMealPlan = new MealPlan(selectedMealId);
            mealPlanTableModel.addToMealPlan(newMealPlan);

            mealPlan = newMealPlan;
        }

        for (DayOfWeek selectedDay : selectedDays) {
            mealPlan.setRecipe(selectedDay, recipe);
        }

        mealPlanTableModel.fireTableDataChanged();
    }
}
