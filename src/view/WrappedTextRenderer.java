package view;

import java.awt.Component;
import java.awt.Dimension;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.table.TableCellRenderer;

// Fully AI generated - https://chatgpt.com/share/6b0ca6db-e78c-83ea-a0f1-7abee16c7810
public class WrappedTextRenderer extends JTextArea implements TableCellRenderer {

    public WrappedTextRenderer() {
        setLineWrap(true);
        setWrapStyleWord(true);
        setOpaque(true);
        setBorder(null);
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table,
            Object value,
            boolean isSelected,
            boolean hasFocus,
            int row,
            int column) {

        // Set the cell text
        setText(value == null ? "" : value.toString());

        // Set the font
        setFont(table.getFont());

        // Set the cell colors
        if (isSelected) {
            setBackground(table.getSelectionBackground());
            setForeground(table.getSelectionForeground());
        } else {
            setBackground(table.getBackground());
            setForeground(table.getForeground());
        }

        // Set the cell width so text can wrap
        int columnWidth = table.getColumnModel()
                .getColumn(column)
                .getWidth();

        setSize(columnWidth, Short.MAX_VALUE);

        // Calculate the required height
        Dimension preferredSize = getPreferredSize();

        // Increase row height when necessary
        if (table.getRowHeight(row) < preferredSize.height) {
            table.setRowHeight(row, preferredSize.height);
        }

        return this;
    }
}
