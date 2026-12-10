package kz.passguard.ui;

import kz.passguard.model.PasswordAnalysisResult;
import kz.passguard.service.PasswordAnalyzer;
import org.junit.jupiter.api.Test;

import javax.swing.AbstractButton;
import javax.swing.JPasswordField;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import java.awt.Component;
import java.awt.Container;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;

class PasswordUiTest {
    private final PasswordAnalyzer analyzer = new PasswordAnalyzer();

    @Test
    void inputControlsToggleVisibilitySubmitOnEnterAndClear() throws Exception {
        AtomicInteger submits = new AtomicInteger();
        AtomicInteger clears = new AtomicInteger();
        AtomicReference<PasswordInputPanel> reference = new AtomicReference<>();
        SwingUtilities.invokeAndWait(() -> {
            PasswordInputPanel panel = new PasswordInputPanel(submits::incrementAndGet, () -> {
                clears.incrementAndGet();
                reference.get().clearPassword();
            });
            reference.set(panel);
            JPasswordField field = find(panel, JPasswordField.class);
            assertNotNull(field);
            JLabel lastAnalysis = labels(panel).stream().filter(label -> label.getText().equals("Соңғы талдау нәтижесі")).findFirst().orElseThrow();
            assertFalse(lastAnalysis.isVisible());
            field.setText("Pass123!");
            char hidden = field.getEchoChar();
            findButton(panel, "Көрсету").doClick(0);
            assertEquals(0, field.getEchoChar());
            findButton(panel, "Жасыру").doClick(0);
            assertEquals(hidden, field.getEchoChar());
            field.getActionMap().get("analyze").actionPerformed(null);
            assertEquals(1, submits.get());
            panel.showLastAnalysisCaption();
            assertTrue(lastAnalysis.isVisible());
            findButton(panel, "Тазалау").doClick(0);
            assertEquals(1, clears.get());
            assertEquals(0, field.getPassword().length);
            assertFalse(lastAnalysis.isVisible());
        });
    }

    @Test
    void criteriaShowPassFailAndResetStates() throws Exception {
        PasswordAnalysisResult weak = analyzer.analyze("password");
        PasswordAnalysisResult strong = analyzer.analyze("Aq7!mZ2#vP9@xR");
        SwingUtilities.invokeAndWait(() -> {
            PasswordCriteriaPanel panel = new PasswordCriteriaPanel();
            assertTrue(marks(panel).stream().allMatch(mark -> mark.getState() == CriterionMark.State.PENDING));
            panel.showResult(weak);
            assertFalse(panel.allPassed(weak));
            assertTrue(marks(panel).stream().anyMatch(mark -> mark.getState() == CriterionMark.State.FAILED));
            assertTrue(labels(panel).stream().anyMatch(label -> UiStyle.DANGER.equals(label.getForeground())));
            panel.showResult(strong);
            assertTrue(panel.allPassed(strong));
            assertTrue(marks(panel).stream().allMatch(mark -> mark.getState() == CriterionMark.State.PASSED));
            assertTrue(labels(panel).stream().allMatch(label -> UiStyle.SUCCESS.equals(label.getForeground())));
            panel.reset();
            assertTrue(marks(panel).stream().allMatch(mark -> mark.getState() == CriterionMark.State.PENDING));
        });
    }

    @Test
    void resultPanelReplacesRatingEntropyAndAdviceAndCanReset() throws Exception {
        PasswordAnalysisResult weak = analyzer.analyze("12345678");
        PasswordAnalysisResult strong = analyzer.analyze("Aq7!mZ2#vP9@xR");
        SwingUtilities.invokeAndWait(() -> {
            PasswordResultPanel panel = new PasswordResultPanel();
            panel.showResult(weak);
            assertTrue(labels(panel).stream().anyMatch(label -> label.getText().contains("Әлсіз")));
            assertTrue(textAreas(panel).getFirst().getText().contains("12"));
            panel.showResult(strong);
            assertTrue(labels(panel).stream().anyMatch(label -> label.getText().contains("Күшті")));
            assertFalse(labels(panel).stream().anyMatch(label -> label.getText().contains("Әлсіз")));
            assertTrue(labels(panel).stream().anyMatch(label -> label.getText().contains("bits")));
            JLabel entropyTitle = labels(panel).stream().filter(label -> label.getText().equals("Болжамды энтропия")).findFirst().orElseThrow();
            assertEquals("Энтропия — теориялық бағалау. Құпиясөздің жалпы беріктігі басқа қауіпсіздік шарттарын да ескереді", entropyTitle.getToolTipText());
            assertTrue(labels(panel).stream().filter(label -> label.getText().contains("Күшті"))
                    .findFirst().orElseThrow().getToolTipText().contains("қайталанатын пароль"));
            panel.reset();
            assertTrue(labels(panel).stream().anyMatch(label -> label.getText().contains("Әзірге нәтиже жоқ")));
        });
    }

    private static <T extends Component> T find(Container parent, Class<T> type) {
        for (Component component : parent.getComponents()) {
            if (type.isInstance(component)) return type.cast(component);
            if (component instanceof Container child) {
                T found = find(child, type);
                if (found != null) return found;
            }
        }
        return null;
    }

    private static AbstractButton findButton(Container parent, String text) {
        for (Component component : parent.getComponents()) {
            if (component instanceof AbstractButton button && text.equals(button.getText())) return button;
            if (component instanceof Container child) {
                AbstractButton found = findButton(child, text);
                if (found != null) return found;
            }
        }
        return null;
    }

    private static List<JLabel> labels(Container parent) {
        List<JLabel> result = new ArrayList<>();
        for (Component component : parent.getComponents()) {
            if (component instanceof JLabel label) result.add(label);
            if (component instanceof Container child) result.addAll(labels(child));
        }
        return result;
    }

    private static List<CriterionMark> marks(Container parent) {
        List<CriterionMark> result = new ArrayList<>();
        for (Component component : parent.getComponents()) {
            if (component instanceof CriterionMark mark) result.add(mark);
            if (component instanceof Container child) result.addAll(marks(child));
        }
        return result;
    }

    private static List<JTextArea> textAreas(Container parent) {
        List<JTextArea> result = new ArrayList<>();
        for (Component component : parent.getComponents()) {
            if (component instanceof JTextArea textArea) result.add(textArea);
            if (component instanceof Container child) result.addAll(textAreas(child));
        }
        return result;
    }
}
