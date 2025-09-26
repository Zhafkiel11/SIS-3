package scr;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

/**
 * A utility class for creating consistent UI components.
 */
public final class UIUtils {

    /**
     * Loads an icon from the resource path and scales it.
     *
     * @param path   The resource path to the icon.
     * @param width  The desired width.
     * @param height The desired height.
     * @return An ImageIcon, or null if the resource is not found.
     */
    public static ImageIcon loadScaledIcon(String path, int width, int height) {
        URL resourceUrl = UIUtils.class.getResource(path);
        if (resourceUrl == null) {
            System.err.println("Icon not found: " + path);
            return null;
        }
        ImageIcon originalIcon = new ImageIcon(resourceUrl);
        Image scaledImage = originalIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaledImage);
    }

    /**
     * Creates a styled JButton with a solid background and hover effects.
     *
     * @param text    The button text.
     * @param bgColor The background color.
     * @return A styled JButton.
     */
    public static JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                // Custom painting for rounded corners
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Use the button's current background color (handles hover)
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15); // 15 is the arc radius
                g2.dispose();

                // Let the superclass paint the text and icon
                super.paintComponent(g);
            }
        };
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(new RoundedBorder(15)); // Use the custom rounded border
        button.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Set the hand cursor for buttons
        button.setContentAreaFilled(false); // We are painting the background ourselves
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        return button;
    }
}