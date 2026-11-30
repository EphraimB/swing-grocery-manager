package view;

import java.awt.BorderLayout;
import javax.swing.JPanel;

public class GroceriesPanel extends JPanel {

    public GroceriesPanel() {
        setLayout(new BorderLayout());

        // Add a panel for the +/- buttons
        GroceriesManagement groceriesManagement = new GroceriesManagement();
    }
}
