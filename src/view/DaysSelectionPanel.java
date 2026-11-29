package view;

import javax.swing.JCheckBox;
import javax.swing.JPanel;

import utils.AppFonts;

public class DaysSelectionPanel extends JPanel {

    private JCheckBox sunday, monday, tuesday, wednesday, thursday, friday, saturday;

    public DaysSelectionPanel() {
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

        add(sunday);
        add(monday);
        add(tuesday);
        add(wednesday);
        add(thursday);
        add(friday);
        add(saturday);
    }
}
