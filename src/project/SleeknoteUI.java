package project;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

public class SleeknoteUI {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(
                "de.javasoft.synthetica.simple2d.SyntheticaSimple2DLookAndFeel"
            );
        } catch (Exception | Error ex) {   // <-- catch Error too
            Logger.getLogger(SleeknoteUI.class.getName())
                  .log(Level.WARNING, "Look & Feel failed, using default", ex);
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        java.awt.EventQueue.invokeLater(() -> {
            new Login().setVisible(true);
        });
    }
}