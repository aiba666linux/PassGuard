package kz.passguard.ui;

import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JPasswordField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;

public class PasswordInputPanel extends RoundedPanel {
    private final JPasswordField passwordField = new JPasswordField();
    private final RoundedButton visibilityButton = new RoundedButton("Көрсету", false);
    private final RoundedButton analyzeButton = new RoundedButton("Тексеру", true);
    private final RoundedButton clearButton = new RoundedButton("Тазалау", false);
    private final JLabel lastAnalysisCaption = new JLabel("Соңғы талдау нәтижесі");
    private final char defaultEcho;

    public PasswordInputPanel(Runnable analyzeAction, Runnable clearAction) {
        super(14);
        setLayout(new BorderLayout(0, 10));
        setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));

        JLabel label = new JLabel("Құпиясөзді енгізіңіз");
        label.setFont(UiStyle.BODY_BOLD);
        label.setForeground(UiStyle.TEXT);
        add(label, BorderLayout.NORTH);

        defaultEcho = passwordField.getEchoChar();
        passwordField.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 15));
        passwordField.setForeground(UiStyle.TEXT);
        passwordField.setCaretColor(UiStyle.ACCENT);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UiStyle.BORDER), BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        passwordField.setPreferredSize(new Dimension(300, 42));
        passwordField.setToolTipText("Құпиясөз осы компьютерде ғана тексеріледі.");

        JPanel fieldRow = new JPanel(new BorderLayout(8, 0));
        fieldRow.setOpaque(false);
        fieldRow.add(passwordField, BorderLayout.CENTER);
        fieldRow.add(visibilityButton, BorderLayout.EAST);
        add(fieldRow, BorderLayout.CENTER);

        JPanel actions = new JPanel();
        actions.setLayout(new BoxLayout(actions, BoxLayout.Y_AXIS));
        actions.setOpaque(false);
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        buttons.setOpaque(false);
        buttons.add(analyzeButton);
        buttons.add(clearButton);
        lastAnalysisCaption.setFont(UiStyle.SMALL);
        lastAnalysisCaption.setForeground(UiStyle.SECONDARY);
        lastAnalysisCaption.setBorder(BorderFactory.createEmptyBorder(4, 8, 0, 0));
        lastAnalysisCaption.setVisible(false);
        actions.add(buttons);
        actions.add(lastAnalysisCaption);
        add(actions, BorderLayout.SOUTH);

        visibilityButton.addActionListener(e -> toggleVisibility());
        analyzeButton.addActionListener(e -> analyzeAction.run());
        clearButton.addActionListener(e -> clearAction.run());
        passwordField.getInputMap().put(KeyStroke.getKeyStroke("ENTER"), "analyze");
        passwordField.getActionMap().put("analyze", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) { analyzeAction.run(); }
        });
    }

    public char[] password() { return passwordField.getPassword(); }
    public void clearPassword() { passwordField.setText(""); passwordField.setEchoChar(defaultEcho); visibilityButton.setText("Көрсету"); lastAnalysisCaption.setVisible(false); }
    public void showLastAnalysisCaption() { lastAnalysisCaption.setVisible(true); }
    public void setBusy(boolean busy) { analyzeButton.setEnabled(!busy); visibilityButton.setEnabled(!busy); passwordField.setEnabled(!busy); clearButton.setEnabled(true); }
    public void focusInput() { passwordField.requestFocusInWindow(); }

    private void toggleVisibility() {
        boolean hidden = passwordField.getEchoChar() != 0;
        passwordField.setEchoChar(hidden ? (char) 0 : defaultEcho);
        visibilityButton.setText(hidden ? "Жасыру" : "Көрсету");
    }
}
