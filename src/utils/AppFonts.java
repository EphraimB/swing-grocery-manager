package utils;

import java.awt.Font;
import java.io.File;

public class AppFonts {

    private static final Font BASE_FONT;

    static {
        try {
            BASE_FONT = Font.createFont(
                    Font.TRUETYPE_FONT,
                    new File("fonts/Ephraimbecker-Regular.ttf")
            );
        } catch (Exception e) {
            throw new RuntimeException("Failed to load custom font", e);
        }
    }

    public static Font regular(float size) {
        return BASE_FONT.deriveFont(size);
    }
}
