package view;

import javax.swing.JButton;
import javax.swing.JSplitPane;

public class AssignRecipesToDaysSplitPane extends JSplitPane {

    // Initialize the days selection panel
    DaysSelectionPanel daysSelectionPanel = new DaysSelectionPanel();

    public AssignRecipesToDaysSplitPane(AssignRecipesSplitPane assignRecipesSplitPane) {
        // Split vertically
        super(JSplitPane.VERTICAL_SPLIT);

        // Set the components
        setTopComponent(assignRecipesSplitPane);
        setBottomComponent(daysSelectionPanel);

        setResizeWeight(0.90);
        setDividerSize(0);
    }

    public JButton getAddToMealPlanButton() {
        return daysSelectionPanel.getAddToMealPlanButton();
    }
}
