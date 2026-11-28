package view;

import java.awt.BorderLayout;
import java.util.ArrayList;

import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;

import controller.MealController;
import controller.RecipeController;
import model.Meals;
import model.MealsListModel;
import model.Recipe;
import utils.AppFonts;

public class MealsPanel extends JPanel {

    JList<Meals> mealList;

    public MealsPanel() {
        setLayout(new BorderLayout());

        // Add a panel for the add/edit/remove buttons
        MealManagement mealManagement = new MealManagement();
        add(mealManagement, BorderLayout.NORTH);

        // Initialize the recipe list model
        MealsListModel mealsListModel = new MealsListModel(new ArrayList<>());

        // Create a new JList with the recipe list model
        mealList = new JList<>(mealsListModel);
        mealList.setFont(AppFonts.text(30f));

        // Initialize the controller
        MealController mealController = new MealController(mealManagement, mealsListModel, this);

        // Only allow one selection at a time
        mealList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Adds the list to the JPanel
        add(new JScrollPane(mealList), BorderLayout.CENTER);
    }

    // Expose the meal list
    public JList<Meals> getMealList() {
        return mealList;
    }
}
