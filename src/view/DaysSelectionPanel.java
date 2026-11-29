package view;

import java.awt.BorderLayout;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

import utils.AppFonts;

public class DaysSelectionPanel extends JPanel {

    JButton addToMealPlanButton;

    private final JCheckBox sunday, monday, tuesday, wednesday, thursday, friday, saturday;

    public DaysSelectionPanel() {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("3. Select the days");
        title.setFont(AppFonts.text(40f));
        add(title, BorderLayout.NORTH);

        JPanel checkboxPanel = new JPanel();

        sunday = new JCheckBox("Sunday");
        sunday.setFont(AppFonts.text(40f));

        monday = new JCheckBox("Monday");
        monday.setFont(AppFonts.text(40f));

        tuesday = new JCheckBox("Tuesday");
        tuesday.setFont(AppFonts.text(40f));

        wednesday = new JCheckBox("Wednesday");
        wednesday.setFont(AppFonts.text(40f));

        thursday = new JCheckBox("Thursday");
        thursday.setFont(AppFonts.text(40f));

        friday = new JCheckBox("Friday");
        friday.setFont(AppFonts.text(40f));

        saturday = new JCheckBox("Saturday");
        saturday.setFont(AppFonts.text(40f));

        checkboxPanel.add(sunday);
        checkboxPanel.add(monday);
        checkboxPanel.add(tuesday);
        checkboxPanel.add(wednesday);
        checkboxPanel.add(thursday);
        checkboxPanel.add(friday);
        checkboxPanel.add(saturday);

        add(checkboxPanel, BorderLayout.CENTER);

        addToMealPlanButton = new JButton("Add to Meal Plan");
        addToMealPlanButton.setEnabled(false);
        add(addToMealPlanButton, BorderLayout.SOUTH);
    }

    public JButton getAddToMealPlanButton() {
        return addToMealPlanButton;
    }
}
