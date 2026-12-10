package kz.passguard.ui;

import javax.swing.JComponent;
import java.awt.BasicStroke;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/** Small criteria indicator drawn with vector strokes, independent of symbol fonts. */
public final class CriterionMark extends JComponent {
    public enum State { PENDING, PASSED, FAILED }

    private State state = State.PENDING;

    public CriterionMark() {
        setOpaque(false);
        setPreferredSize(new Dimension(14, 14));
        setMinimumSize(new Dimension(14, 14));
        setMaximumSize(new Dimension(14, 14));
    }

    public State getState() { return state; }

    public void setState(State state) {
        this.state = state;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        switch (state) {
            case PENDING -> {
                g.setColor(UiStyle.BORDER);
                g.setStroke(new BasicStroke(1.4f));
                g.drawOval(3, 3, 8, 8);
            }
            case PASSED -> {
                g.setColor(UiStyle.SUCCESS);
                g.drawLine(2, 7, 5, 10);
                g.drawLine(5, 10, 12, 3);
            }
            case FAILED -> {
                g.setColor(UiStyle.DANGER);
                g.drawLine(3, 3, 11, 11);
                g.drawLine(11, 3, 3, 11);
            }
        }
        g.dispose();
    }
}
