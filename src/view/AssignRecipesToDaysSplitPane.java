package view;

import javax.swing.JSplitPane;

public class AssignRecipesToDaysSplitPane extends JSplitPane {

    public AssignRecipesToDaysSplitPane(AssignRecipesSplitPane assignRecipesSplitPane) {
        // Split vertically
        super(JSplitPane.VERTICAL_SPLIT);

        // Initialize the days selection panel
        DaysSelectionPanel daysSelectionPanel = new DaysSelectionPanel();

        // Set the components
        setTopComponent(assignRecipesSplitPane);
        setBottomComponent(daysSelectionPanel);

        setResizeWeight(0.90);
        setDividerSize(0);
    }
}
