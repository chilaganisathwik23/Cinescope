package cinescope;

import javax.swing.*;
import java.awt.*;

public class WelcomeFrame extends JFrame {
    public WelcomeFrame() {
        setTitle("CineScope - Welcome");

        // setting size
        setSize(1200, 700);
        setLocationRelativeTo(null); // center it
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Creating Label
        JLabel title = new JLabel("🎬 Welcome to CineScope 🎬", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 50));
        title.setForeground(new Color(40, 40, 200));

        add(title);

       //To open main after waiting 3 sec
        new Thread(() -> {
            try {
                Thread.sleep(3000);
                dispose();
                new MainMenu(); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();

        setVisible(true);
    }
}
