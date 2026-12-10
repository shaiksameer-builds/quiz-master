
package com.mycompany.quiz_master;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.JOptionPane;
import javax.swing.WindowConstants;

public class main {

    public static void main(String[] args) {

        // Launch the application on the Swing Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {

            try {
                // Set the system look and feel
                UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
                );

                // Create and display the QuizMaster window
                quizframe frame = new quizframe();

                frame.setDefaultCloseOperation(
                    WindowConstants.EXIT_ON_CLOSE
                );

                frame.setLocationRelativeTo(null);
                frame.setVisible(true);

            } catch (Exception e) {

                e.printStackTrace();

                JOptionPane.showMessageDialog(
                    null,
                    "Failed to start QuizMaster:\n" + e.getMessage(),
                    "Startup Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }
}

