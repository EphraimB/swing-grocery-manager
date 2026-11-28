package view;

import java.awt.Dimension;
import java.awt.Image;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;

public class IconButton extends JButton {

    public IconButton(String imagePath) {
        try {
            Image img = ImageIO.read(
                    getClass().getResource(imagePath)
            );

            setIcon(new ImageIcon(img));

            setPreferredSize(new Dimension(
                    img.getWidth(null),
                    img.getHeight(null)
            ));

        } catch (Exception ex) {
            System.out.println(ex);
        }

        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
    }
}
