package view;

import javax.swing.JSplitPane;
import model.MealsListModel;
import model.RecipeListModel;

public class AssignRecipesSplitPane extends JSplitPane {

    public AssignRecipesSplitPane(RecipeListModel recipeListModel, MealsListModel mealsListModel) {
        // Splits the JSplitPane horizontally
        super(JSplitPane.HORIZONTAL_SPLIT);

        // Initialize the panels
        RecipeSelectionPanel recipeSelectionPanel = new RecipeSelectionPanel(recipeListModel);
        MealsSelectionPanel mealsSelectionPanel = new MealsSelectionPanel(mealsListModel);

        // Set the panels
        setLeftComponent(recipeSelectionPanel);
        setRightComponent(mealsSelectionPanel);

        setResizeWeight(0.50);
        setDividerSize(0);
    }
}
