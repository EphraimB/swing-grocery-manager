package view;

import controller.AssignRecipesController;
import javax.swing.JSplitPane;
import model.MealPlanTableModel;
import model.MealsListModel;
import model.RecipeListModel;

public class AssignRecipesToDaysSplitPane extends JSplitPane {

    public AssignRecipesToDaysSplitPane(RecipeListModel recipeListModel, MealsListModel mealsListModel, MealPlanTableModel mealPlanTableModel, DaysSelectionPanel daysSelectionPanel) {
        // Split vertically
        super(JSplitPane.VERTICAL_SPLIT);

        // Set the components
        AssignRecipesSplitPane assignRecipesSplitPane = new AssignRecipesSplitPane(recipeListModel, mealsListModel);

        setTopComponent(assignRecipesSplitPane);
        setBottomComponent(daysSelectionPanel);

        setResizeWeight(0.90);
        setDividerSize(0);

        AssignRecipesController controller
                = new AssignRecipesController(
                        assignRecipesSplitPane,
                        daysSelectionPanel,
                        mealPlanTableModel,
                        recipeListModel,
                        mealsListModel
                );
    }
}
