package view;

import java.util.List;
import javax.swing.JSplitPane;
import model.Groceries;
import model.RecipeListModel;

/**
 *
 * SplitPane.java
 *
 * Author: Ephraim Becker
 *
 * The recipe tab master-detail recipe content
 */
public class SplitPane extends JSplitPane {

    public SplitPane(Stepper stepper, RecipeListModel recipeListModel, List<Groceries> groceriesList) {
        // Splits the JSplitPane horizontally
        super(JSplitPane.HORIZONTAL_SPLIT);

        // Initialize both panels
        RecipePanel recipePanel = new RecipePanel(stepper, recipeListModel);

        IngredientsPanel ingredientsPanel = new IngredientsPanel(recipePanel.getRecipeList(), groceriesList);

        // Set them
        setLeftComponent(recipePanel);
        setRightComponent(ingredientsPanel);

        setResizeWeight(0.50);
        setDividerSize(0);
    }
}
