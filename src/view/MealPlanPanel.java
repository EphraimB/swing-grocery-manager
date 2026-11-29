package view;

import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import model.MealPlanTableModel;
import utils.AppFonts;

/**
 *
 * MealPlanTable.java
 *
 * Author: Ephraim Becker
 *
 * The table for the meal plan
 */
public class MealPlanPanel extends JPanel {

    public MealPlanPanel(MealPlanTableModel mealPlanTableModel) {
        // Set the layout to a border layout
        setLayout(new BorderLayout());

        // Create the JTable with the initialized table model
        JTable mealPlanTable = new JTable(mealPlanTableModel);
        mealPlanTable.setFont(AppFonts.text(25f));

        for (int i = 4; i <= 10; i++) {
            mealPlanTable.getColumnModel()
                    .getColumn(i)
                    .setPreferredWidth(200);
        }

        // Hide the ID, Meal ID, and Recipe ID column (model column 0, 1, and 2)
        for (int i = 2; i >= 0; i--) {
            mealPlanTable.removeColumn(
                    mealPlanTable.getColumnModel().getColumn(i)
            );
        }

        // Center for the full space
        add(new JScrollPane(mealPlanTable), BorderLayout.CENTER);
    }
}
