package view;

import javax.swing.JPanel;
import javax.swing.JSplitPane;
import model.RecipeListModel;

public class AssignRecipesSplitPane extends JSplitPane {

    public AssignRecipesSplitPane(RecipeListModel recipeListModel) {
        // Splits the JSplitPane horizontally
        super(JSplitPane.HORIZONTAL_SPLIT);

        // Initialize the panels
        RecipeSelectionPanel recipeSelectionPanel = new RecipeSelectionPanel(recipeListModel);

        // Set the panels
        setLeftComponent(recipeSelectionPanel);
        setRightComponent(new JPanel());
    }
}
