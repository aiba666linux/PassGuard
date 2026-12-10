package kz.passguard.ui;

import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class RoundedPanel extends JPanel {
    private final int radius;
    private final Color fill;
    private final Color outline;

    public RoundedPanel(int radius) {
        this(radius, UiStyle.SURFACE, UiStyle.BORDER);
    }

    public RoundedPanel(int radius, Color fill, Color outline) {
        this.radius = radius;
        this.fill = fill;
        this.outline = outline;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int inset = 1;
        g.setColor(fill);
        g.fillRoundRect(inset, inset, getWidth() - 2 * inset - 1, getHeight() - 2 * inset - 1, radius, radius);
        if (outline != null) {
            g.setColor(outline);
            g.setStroke(new BasicStroke(1f));
            g.drawRoundRect(inset, inset, getWidth() - 2 * inset - 1, getHeight() - 2 * inset - 1, radius, radius);
        }
        g.dispose();
        super.paintComponent(graphics);
    }
}
