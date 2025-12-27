import javax.swing.*;
import java.awt.*;

public class EyeCareReminder {

    private static final int INTERVAL_MINUTES = 20;

    public static void main(String[] args) {

        System.setProperty("java.awt.headless", "false");

        new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(INTERVAL_MINUTES * 60 * 1000);
                    showPopup();
                } catch (InterruptedException ignored) {}
            }
        }).start();
    }

    private static void showPopup() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("20-20-20 Eye Care 👁️");
            frame.setAlwaysOnTop(true);
            frame.setSize(600, 600);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            JLabel label = new JLabel(
                "<html><center>" +
                "<h2>20-20-20 Rule</h2>" +
                "Look 20 feet away<br>" +
                "for 20 seconds 👁️" +
                "</center></html>",
                SwingConstants.CENTER
            );

            JButton closeBtn = new JButton("Close");
            closeBtn.addActionListener(e -> frame.dispose());

            frame.add(label, BorderLayout.CENTER);
            frame.add(closeBtn, BorderLayout.SOUTH);
            frame.setVisible(true);
        });
    }
}
