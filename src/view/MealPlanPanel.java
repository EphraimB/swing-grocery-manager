package view;

import java.awt.BorderLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import model.MealPlanTableModel;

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
        setLayout(new BorderLayout());

        // Create the JTable with the initialized table model
        JTable ingredientsTable = new JTable(mealPlanTableModel);

        add(new JScrollPane(ingredientsTable), BorderLayout.CENTER);
    }
}
