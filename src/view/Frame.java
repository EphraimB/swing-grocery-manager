package view;

import javax.swing.JFrame;

public class Frame extends JFrame {

    public Frame() {
        super("Grocery manager");

        Header header = new Header();
        add(header);

        // Program exits on close
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Sets window size to fit the content
        pack();

        // Centers the window
        setLocationRelativeTo(null);
    }
}
