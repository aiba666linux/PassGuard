package kz.passguard.ui;

import kz.passguard.model.PasswordAnalysisResult;
import kz.passguard.model.PasswordStrength;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.List;

public class PasswordResultPanel extends RoundedPanel {
    private final JLabel strengthLabel = new JLabel("Әзірге нәтиже жоқ");
    private final JLabel entropyLabel = new JLabel("— bits");
    private final JLabel entropyCaption = new JLabel("Болжамды энтропия");
    private final JLabel entropyHint = new JLabel("<html><div style='width:260px'>Энтропия — теориялық бағалау. Құпиясөздің жалпы беріктігі басқа қауіпсіздік шарттарын да ескереді</div></html>");
    private final StrengthMeter meter = new StrengthMeter();
    private final PasswordCriteriaPanel criteria = new PasswordCriteriaPanel();
    private final JTextArea recommendations = new JTextArea("Құпиясөзді енгізіп, тексеруді бастаңыз.");

    public PasswordResultPanel() {
        super(14);
        setLayout(new BorderLayout(0, 12));
        setBorder(BorderFactory.createEmptyBorder(15, 18, 15, 18));

        JPanel heading = new JPanel(new BorderLayout());
        heading.setOpaque(false);
        JPanel level = new JPanel();
        level.setOpaque(false);
        level.setLayout(new BoxLayout(level, BoxLayout.Y_AXIS));
        JLabel headingLabel = new JLabel("Құпиясөз беріктігі");
        headingLabel.setFont(UiStyle.BODY_BOLD);
        headingLabel.setForeground(UiStyle.TEXT);
        strengthLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 19));
        strengthLabel.setForeground(UiStyle.SECONDARY);
        strengthLabel.setToolTipText("Қорытынды деңгей энтропиямен бірге ұзындық пен үлгілерді ескереді: 8 таңбадан қысқа не жиі, тізбекті немесе қайталанатын пароль — WEAK; қалған жағдайда ұзындық 12-ден аз немесе энтропия 35 биттен аз болса — MEDIUM; өзге жағдайда STRONG, ал ұзындық кемінде 16 және энтропия кемінде 80 бит болса — VERY STRONG.");
        level.add(headingLabel);
        level.add(Box.createVerticalStrut(6));
        level.add(strengthLabel);
        JPanel entropy = new JPanel();
        entropy.setOpaque(false);
        entropy.setLayout(new BoxLayout(entropy, BoxLayout.Y_AXIS));
        entropyCaption.setFont(UiStyle.SMALL);
        entropyCaption.setForeground(UiStyle.SECONDARY);
        entropyCaption.setToolTipText("Энтропия — теориялық бағалау. Құпиясөздің жалпы беріктігі басқа қауіпсіздік шарттарын да ескереді");
        entropyLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 17));
        entropyLabel.setForeground(UiStyle.TEXT);
        entropyHint.setFont(UiStyle.SMALL);
        entropyHint.setForeground(UiStyle.SECONDARY);
        entropyHint.setToolTipText("Энтропия — теориялық бағалау. Құпиясөздің жалпы беріктігі басқа қауіпсіздік шарттарын да ескереді");
        entropy.add(entropyCaption);
        entropy.add(Box.createVerticalStrut(4));
        entropy.add(entropyLabel);
        entropy.add(Box.createVerticalStrut(3));
        entropy.add(entropyHint);
        heading.add(level, BorderLayout.CENTER);
        heading.add(entropy, BorderLayout.EAST);

        JPanel middle = new JPanel();
        middle.setOpaque(false);
        middle.setLayout(new BoxLayout(middle, BoxLayout.Y_AXIS));
        meter.setAlignmentX(LEFT_ALIGNMENT);
        meter.setMaximumSize(new Dimension(Integer.MAX_VALUE, 10));
        middle.add(meter);
        middle.add(Box.createVerticalStrut(12));
        JLabel criteriaTitle = new JLabel("Тексеру талаптары");
        criteriaTitle.setFont(UiStyle.BODY_BOLD);
        criteriaTitle.setForeground(UiStyle.TEXT);
        criteriaTitle.setAlignmentX(LEFT_ALIGNMENT);
        middle.add(criteriaTitle);
        middle.add(criteria);

        JPanel advice = new JPanel(new BorderLayout(0, 5));
        advice.setOpaque(false);
        JLabel adviceTitle = new JLabel("Ұсыныстар");
        adviceTitle.setFont(UiStyle.BODY_BOLD);
        adviceTitle.setForeground(UiStyle.TEXT);
        advice.add(adviceTitle, BorderLayout.NORTH);
        recommendations.setEditable(false);
        recommendations.setOpaque(false);
        recommendations.setForeground(UiStyle.SECONDARY);
        recommendations.setFont(UiStyle.SMALL);
        recommendations.setLineWrap(true);
        recommendations.setWrapStyleWord(true);
        recommendations.setBorder(null);
        advice.add(recommendations, BorderLayout.CENTER);

        JPanel body = new JPanel(new BorderLayout(0, 10));
        body.setOpaque(false);
        body.add(middle, BorderLayout.NORTH);
        body.add(advice, BorderLayout.CENTER);
        add(heading, BorderLayout.NORTH);
        add(body, BorderLayout.CENTER);
    }

    public void showResult(PasswordAnalysisResult result) {
        PasswordStrength strength = result.strength();
        strengthLabel.setText(displayName(strength));
        strengthLabel.setForeground(color(strength));
        entropyLabel.setText(String.format(java.util.Locale.ROOT, "%.1f bits", result.entropyBits()));
        meter.setStrength(strength);
        criteria.showResult(result);
        List<String> advice = result.recommendations();
        if (criteria.allPassed(result) && !result.repeatedCharacters() && !result.simpleSequence()) {
            recommendations.setText("Құпиясөздің негізгі талаптары орындалған.");
        } else {
            recommendations.setText(String.join("\n", advice.stream().map(item -> "•  " + item).toList()));
        }
    }

    public void reset() {
        strengthLabel.setText("Әзірге нәтиже жоқ");
        strengthLabel.setForeground(UiStyle.SECONDARY);
        entropyLabel.setText("— bits");
        meter.setStrength(null);
        criteria.reset();
        recommendations.setText("Құпиясөзді енгізіп, тексеруді бастаңыз.");
    }

    private static String displayName(PasswordStrength strength) {
        return switch (strength) {
            case WEAK -> "Әлсіз  ·  WEAK";
            case MEDIUM -> "Орташа  ·  MEDIUM";
            case STRONG -> "Күшті  ·  STRONG";
            case VERY_STRONG -> "Өте күшті  ·  VERY STRONG";
        };
    }

    private static java.awt.Color color(PasswordStrength strength) {
        return switch (strength) {
            case WEAK -> UiStyle.DANGER;
            case MEDIUM -> UiStyle.WARNING;
            case STRONG, VERY_STRONG -> UiStyle.SUCCESS;
        };
    }

    private static final class StrengthMeter extends JPanel {
        private PasswordStrength strength;
        StrengthMeter() { setOpaque(false); setPreferredSize(new Dimension(100, 10)); }
        void setStrength(PasswordStrength strength) { this.strength = strength; repaint(); }
        @Override protected void paintComponent(java.awt.Graphics graphics) {
            java.awt.Graphics2D g = (java.awt.Graphics2D) graphics.create();
            g.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);
            int h = Math.max(6, getHeight() - 2);
            g.setColor(UiStyle.BORDER);
            g.fillRoundRect(0, 1, getWidth(), h, h, h);
            if (strength != null) {
                float portion = switch (strength) { case WEAK -> .25f; case MEDIUM -> .5f; case STRONG -> .75f; case VERY_STRONG -> 1f; };
                g.setColor(color(strength));
                g.fillRoundRect(0, 1, Math.max(h, Math.round(getWidth() * portion)), h, h, h);
            }
            g.dispose();
        }
    }
}
