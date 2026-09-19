import javax.swing.*;

public class practice {


    public static void main() {

    }
    private static void setSystemLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ReflectiveOperationException | UnsupportedLookAndFeelException exception) {
            // The form still works with Swing's default look and feel.
        }
    }
}
