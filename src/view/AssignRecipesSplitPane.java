package view;

import javax.swing.JList;
import javax.swing.JSplitPane;
import model.Meals;
import model.MealsListModel;
import model.Recipe;
import model.RecipeListModel;

public class AssignRecipesSplitPane extends JSplitPane {

    // Initialize the panels
    RecipeSelectionPanel recipeSelectionPanel;
    MealsSelectionPanel mealsSelectionPanel;

    public AssignRecipesSplitPane(RecipeListModel recipeListModel, MealsListModel mealsListModel) {
        // Splits the JSplitPane horizontally
        super(JSplitPane.HORIZONTAL_SPLIT);

        // Initialize the panels
        recipeSelectionPanel = new RecipeSelectionPanel(recipeListModel);
        mealsSelectionPanel = new MealsSelectionPanel(mealsListModel);

        // Set the panels
        setLeftComponent(recipeSelectionPanel);
        setRightComponent(mealsSelectionPanel);

        setResizeWeight(0.50);
        setDividerSize(0);
    }

    public JList<Recipe> getRecipesList() {
        return recipeSelectionPanel.getRecipeList();
    }

    public JList<Meals> getMealsList() {
        return mealsSelectionPanel.getMealsList();
    }

    // Exposes the selected recipe id
    public int getSelectedRecipeId() {
        return recipeSelectionPanel.getSelectedRecipeId();
    }

    // Exposes the selected recipe id
    public int getSelectedMealId() {
        return mealsSelectionPanel.getSelectedMealId();
    }
}
