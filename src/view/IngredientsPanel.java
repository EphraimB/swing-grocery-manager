package view;

import java.awt.BorderLayout;
import javax.swing.BoxLayout;
import javax.swing.JPanel;

/**
 *
 * IngredientsPanel.java
 *
 * Author: Ephraim Becker
 *
 * The ingredients table content
 */
public class IngredientsPanel extends JPanel {

    public IngredientsPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        // Add a panel for the +/- buttons
        IngredientsManagement ingredientsManagement = new IngredientsManagement();
        add(ingredientsManagement, BorderLayout.NORTH);

    }
}
