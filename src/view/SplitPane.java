package view;

import javax.swing.JSplitPane;

/**
 *
 * SplitPane.java
 *
 * Author: Ephraim Becker
 *
 * The recipe tab master-detail recipe content
 */
public class SplitPane extends JSplitPane {

    public SplitPane(Stepper stepper) {
        // Splits the JSplitPane horizontally
        super(JSplitPane.HORIZONTAL_SPLIT);

        // Initialize both panels
        RecipePanel recipePanel = new RecipePanel(stepper);

        IngredientsPanel ingredientsPanel = new IngredientsPanel(recipePanel.getRecipeList());

        // Set them
        setLeftComponent(recipePanel);
        setRightComponent(ingredientsPanel);
    }
}
