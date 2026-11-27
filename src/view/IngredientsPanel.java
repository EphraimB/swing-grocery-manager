package view;

import java.awt.BorderLayout;
import java.util.ArrayList;

import javax.swing.BoxLayout;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import model.IngredientsTableModel;

/**
 *
 * IngredientsPanel.java
 *
 * Author: Ephraim Becker
 *
 * The ingredients table content
 */
public class IngredientsPanel extends JPanel {

    private final JTable ingredientsTable;

    public IngredientsPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // Add a panel for the +/- buttons
        IngredientsManagement ingredientsManagement = new IngredientsManagement();
        add(ingredientsManagement, BorderLayout.NORTH);

        IngredientsTableModel ingredientsTableModel = new IngredientsTableModel(new ArrayList<>());
        ingredientsTable = new JTable(ingredientsTableModel);

        add(new JScrollPane(ingredientsTable));
    }
}
