package kz.passguard.ui;

import javax.swing.JButton;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

public class RoundedButton extends JButton {
    private final Color baseColor;
    private final Color foregroundColor;
    private final boolean filled;

    public RoundedButton(String text, boolean filled) {
        super(text);
        this.filled = filled;
        baseColor = filled ? UiStyle.ACCENT : UiStyle.SURFACE;
        foregroundColor = filled ? Color.WHITE : UiStyle.TEXT;
        setFont(UiStyle.BODY_BOLD);
        setForeground(foregroundColor);
        setFocusPainted(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setOpaque(false);
        setCursor(java.awt.Cursor.getPredefinedCursor(java.awt.Cursor.HAND_CURSOR));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(9, 16, 9, 16));
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Color fill = getModel().isPressed() ? baseColor.darker() : getModel().isRollover() ? blend(baseColor, Color.WHITE, filled ? .12f : .45f) : baseColor;
        g.setColor(fill);
        g.fillRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 12, 12);
        if (!filled) {
            g.setColor(UiStyle.BORDER);
            g.setStroke(new BasicStroke(1f));
            g.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 12, 12);
        }
        g.dispose();
        super.paintComponent(graphics);
    }

    private static Color blend(Color a, Color b, float amount) {
        return new Color((int) (a.getRed() * (1 - amount) + b.getRed() * amount),
                (int) (a.getGreen() * (1 - amount) + b.getGreen() * amount),
                (int) (a.getBlue() * (1 - amount) + b.getBlue() * amount));
    }
}
