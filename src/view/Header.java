package view;

import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import utils.AppFonts;

public class Header extends JPanel {

    public Header() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Grocery manager");
        title.setFont(AppFonts.regular(60f));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, title.getPreferredSize().height)
        );

        add(title);

        JLabel subtitle = new JLabel("Helping people with executive functioning challenges create shopping lists");
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        add(subtitle);
    }
}
