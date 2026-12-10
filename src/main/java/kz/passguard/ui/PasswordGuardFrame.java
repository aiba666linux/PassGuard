package kz.passguard.ui;

import kz.passguard.model.PasswordAnalysisResult;
import kz.passguard.service.PasswordAnalyzer;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingWorker;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;

public class PasswordGuardFrame extends JFrame {
    private final PasswordAnalyzer analyzer;
    private final PasswordInputPanel inputPanel;
    private final PasswordResultPanel resultPanel = new PasswordResultPanel();
    private AnalysisWorker activeWorker;

    public PasswordGuardFrame() {
        this(new PasswordAnalyzer());
    }

    public PasswordGuardFrame(PasswordAnalyzer analyzer) {
        super("PassGuard — Password Strength Evaluator");
        this.analyzer = analyzer;
        inputPanel = new PasswordInputPanel(this::analyzePassword, this::clearAll);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(650, 500));
        setSize(760, 580);
        setLocationRelativeTo(null);
        setContentPane(createContent());
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { cancelAnalysis(); }
        });
    }

    private JPanel createContent() {
        JPanel base = new JPanel(new BorderLayout());
        base.setBackground(UiStyle.BACKGROUND);
        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JLabel brand = new JLabel("PassGuard");
        brand.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 23));
        brand.setForeground(UiStyle.TEXT);
        JLabel subtitle = new JLabel("Password Strength Evaluator");
        subtitle.setFont(UiStyle.SMALL);
        subtitle.setForeground(UiStyle.SECONDARY);
        header.add(brand, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.CENTER);
        JLabel privacy = new JLabel("Жергілікті талдау · Құпиясөз сақталмайды");
        privacy.setFont(UiStyle.SMALL);
        privacy.setForeground(UiStyle.SECONDARY);
        header.add(privacy, BorderLayout.EAST);

        content.add(header);
        content.add(Box.createVerticalStrut(14));
        content.add(inputPanel);
        content.add(Box.createVerticalStrut(12));
        content.add(resultPanel);

        JScrollPane scroll = new JScrollPane(content);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        base.add(scroll, BorderLayout.CENTER);
        return base;
    }

    private void analyzePassword() {
        if (activeWorker != null) return;
        char[] secret = inputPanel.password();
        if (secret.length == 0) {
            resultPanel.reset();
            inputPanel.clearPassword();
            javax.swing.JOptionPane.showMessageDialog(this, "Алдымен құпиясөз енгізіңіз.", "Құпиясөз жоқ", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            Arrays.fill(secret, '\0');
            inputPanel.focusInput();
            return;
        }

        String password = new String(secret);
        Arrays.fill(secret, '\0');
        inputPanel.setBusy(true);
        activeWorker = new AnalysisWorker(password);
        activeWorker.execute();
    }

    private void clearAll() {
        cancelAnalysis();
        inputPanel.clearPassword();
        inputPanel.setBusy(false);
        resultPanel.reset();
        inputPanel.focusInput();
    }

    private void cancelAnalysis() {
        if (activeWorker != null) {
            activeWorker.cancel(true);
            activeWorker = null;
        }
    }

    private final class AnalysisWorker extends SwingWorker<PasswordAnalysisResult, Void> {
        private String password;

        AnalysisWorker(String password) { this.password = password; }

        @Override
        protected PasswordAnalysisResult doInBackground() {
            String value = password;
            try {
                return analyzer.analyze(value);
            } finally {
                password = null;
                value = null;
            }
        }

        @Override
        protected void done() {
            password = null;
            if (this != activeWorker || isCancelled()) return;
            activeWorker = null;
            inputPanel.setBusy(false);
            try {
                PasswordAnalysisResult result = get();
                inputPanel.clearPassword();
                inputPanel.showLastAnalysisCaption();
                resultPanel.showResult(result);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                inputPanel.clearPassword();
                resultPanel.reset();
            } catch (ExecutionException e) {
                inputPanel.clearPassword();
                resultPanel.reset();
                String message = e.getCause() instanceof IllegalArgumentException
                        ? e.getCause().getMessage() : "Талдау орындалмады. Қайтадан көріңіз.";
                javax.swing.JOptionPane.showMessageDialog(PasswordGuardFrame.this, message, "Талдау қатесі", javax.swing.JOptionPane.WARNING_MESSAGE);
            }
        }
    }
}
