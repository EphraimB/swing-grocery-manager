package view;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import utils.AppFonts;

public class Header extends JPanel {

    public Header() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Grocery manager", SwingConstants.CENTER);
        title.setFont(AppFonts.regular(60f));
        add(title);

        JLabel subtitle = new JLabel("Helping people with executive functioning challenges create shopping lists", SwingConstants.CENTER);
        //subtitle.setFont(AppFonts.regular(30f));
        add(subtitle);
    }
}
