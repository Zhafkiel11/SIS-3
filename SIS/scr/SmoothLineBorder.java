package scr;

import javax.swing.border.LineBorder;
import java.awt.*;

public class SmoothLineBorder extends LineBorder {

    public SmoothLineBorder(Color color, int thickness) {
        super(color, thickness);
    }

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
        Graphics2D g2d = (Graphics2D) g.create();
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(lineColor);
        g2d.setStroke(new BasicStroke(thickness));
        g2d.drawRect(x, y, width - 1, height - 1);
        g2d.dispose();
    }
}
