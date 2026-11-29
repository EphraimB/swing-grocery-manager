package view;

import java.awt.BorderLayout;
import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;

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

        // sunday.addItemListener(e -> updateAddButtonState());
        // monday.addItemListener(e -> updateAddButtonState());
        // tuesday.addItemListener(e -> updateAddButtonState());
        // wednesday.addItemListener(e -> updateAddButtonState());
        // thursday.addItemListener(e -> updateAddButtonState());
        // friday.addItemListener(e -> updateAddButtonState());
        // saturday.addItemListener(e -> updateAddButtonState());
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

    public List<DayOfWeek> getSelectedDays() {
        ArrayList<DayOfWeek> selectedDaysOfWeek = new ArrayList<>();

        if (sunday.isSelected()) {
            selectedDaysOfWeek.add(DayOfWeek.SUNDAY);
        }

        if (monday.isSelected()) {
            selectedDaysOfWeek.add(DayOfWeek.MONDAY);
        }

        if (tuesday.isSelected()) {
            selectedDaysOfWeek.add(DayOfWeek.TUESDAY);
        }

        if (wednesday.isSelected()) {
            selectedDaysOfWeek.add(DayOfWeek.WEDNESDAY);
        }

        if (thursday.isSelected()) {
            selectedDaysOfWeek.add(DayOfWeek.THURSDAY);
        }

        if (friday.isSelected()) {
            selectedDaysOfWeek.add(DayOfWeek.FRIDAY);
        }

        if (saturday.isSelected()) {
            selectedDaysOfWeek.add(DayOfWeek.SATURDAY);
        }

        return selectedDaysOfWeek;
    }

    public JButton getAddToMealPlanButton() {
        return addToMealPlanButton;
    }

    public void updateAddButtonState() {
        boolean hasSelectedDay = !getSelectedDays().isEmpty();

        addToMealPlanButton.setEnabled(hasSelectedDay);
    }

    public JCheckBox getSundayCheckBox() {
        return sunday;
    }

    public JCheckBox getMondayCheckBox() {
        return monday;
    }

    public JCheckBox getTuesdayCheckBox() {
        return tuesday;
    }

    public JCheckBox getWednesdayCheckBox() {
        return wednesday;
    }

    public JCheckBox getThursdayCheckBox() {
        return thursday;
    }

    public JCheckBox getFridayCheckBox() {
        return friday;
    }

    public JCheckBox getSaturdayCheckBox() {
        return saturday;
    }
}
