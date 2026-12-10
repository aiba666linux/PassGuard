package kz.passguard.ui;

import kz.passguard.model.PasswordAnalysisResult;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

public class PasswordCriteriaPanel extends JPanel {
    private final List<CriterionRow> checks = new ArrayList<>();

    public PasswordCriteriaPanel() {
        setOpaque(false);
        setLayout(new GridLayout(3, 2, 10, 5));
        setBorder(BorderFactory.createEmptyBorder(4, 0, 0, 0));
        addCheck("Ұзындығы кемінде 12 таңба");
        addCheck("Кіші әріптер бар");
        addCheck("Үлкен әріптер бар");
        addCheck("Сандар бар");
        addCheck("Арнайы символдар бар");
        addCheck("Жиі парольдер тізімінде жоқ");
    }

    public void reset() {
        for (CriterionRow check : checks) setCheck(check, null);
    }

    public void showResult(PasswordAnalysisResult result) {
        boolean[] passed = {result.length() >= 12, result.lowercase(), result.uppercase(), result.numbers(),
                result.specialCharacters(), !result.commonPassword()};
        for (int i = 0; i < checks.size(); i++) setCheck(checks.get(i), passed[i]);
    }

    public boolean allPassed(PasswordAnalysisResult result) {
        return result.length() >= 12 && result.lowercase() && result.uppercase() && result.numbers()
                && result.specialCharacters() && !result.commonPassword();
    }

    private void addCheck(String title) {
        JPanel row = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 6, 0));
        row.setOpaque(false);
        CriterionMark mark = new CriterionMark();
        JLabel label = new JLabel(title);
        label.setFont(UiStyle.SMALL);
        label.setForeground(UiStyle.SECONDARY);
        row.add(mark);
        row.add(label);
        checks.add(new CriterionRow(mark, label, title));
        add(row);
    }

    private void setCheck(CriterionRow check, Boolean passed) {
        if (passed == null) {
            check.mark().setState(CriterionMark.State.PENDING);
            check.label().setText(check.title());
            check.label().setForeground(UiStyle.SECONDARY);
        } else {
            check.mark().setState(passed ? CriterionMark.State.PASSED : CriterionMark.State.FAILED);
            check.label().setText(check.title());
            check.label().setForeground(passed ? UiStyle.SUCCESS : UiStyle.DANGER);
        }
    }

    private record CriterionRow(CriterionMark mark, JLabel label, String title) {}
}
