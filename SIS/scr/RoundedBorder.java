package scr;

import java.awt.*;
import javax.swing.border.Border;

public class RoundedBorder implements Border {
    private int radius;
    private int thickness;

    public RoundedBorder(int radius) {
        this(radius, 1); // Default thickness to 2
    }

    public RoundedBorder(int radius, int thickness) {
        this.radius = radius;
        this.thickness = thickness;
    }

    @Override
    public Insets getBorderInsets(Component c) {
        int padding = thickness > 0 ? thickness : 1;
        return new Insets(padding + 4, padding + 8, padding + 4, padding + 8);
    }

    @Override
    public boolean isBorderOpaque() {
        return false;
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(AppTheme.BORDER_COLOR);
        g2d.setStroke(new BasicStroke(thickness));
        g2d.drawRoundRect(x + thickness / 2, y + thickness / 2, width - thickness, height - thickness, radius, radius);
        g2d.dispose();
    }
}