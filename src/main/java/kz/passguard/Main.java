package kz.passguard;
import kz.passguard.ui.ConsoleMenu;
import kz.passguard.ui.PasswordGuardFrame;
import javax.swing.SwingUtilities;
import java.awt.GraphicsEnvironment;
import java.util.Arrays;

public final class Main {
    private Main() {}

    public static void main(String[] args) {
        if (Arrays.asList(args).contains("--cli")) {
            new ConsoleMenu().run();
            return;
        }
        if (GraphicsEnvironment.isHeadless()) {
            System.err.println("PassGuard GUI ортасы қолжетімсіз. Консольдік режим үшін --cli параметрін қолданыңыз.");
            return;
        }
        SwingUtilities.invokeLater(() -> new PasswordGuardFrame().setVisible(true));
    }
}
