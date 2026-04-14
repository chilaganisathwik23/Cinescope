package cinescope;

import javax.swing.*;
import java.awt.*;

public class MovieDetailPage extends JFrame {

    public MovieDetailPage(String name, String director, String genre, String duration,
                           String rating, String synopsis, String posterPath) {

        setTitle("CineScope - Details for " + name);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(20, 20));

        // 🖼️ Poster
        JLabel posterLabel;
        try {
            ImageIcon icon = new ImageIcon(posterPath);
            Image scaled = icon.getImage().getScaledInstance(250, 350, Image.SCALE_SMOOTH);
            posterLabel = new JLabel(new ImageIcon(scaled));
        } catch (Exception e) {
            posterLabel = new JLabel("No Image", SwingConstants.CENTER);
        }

        // 📋 Info panel
        JTextArea info = new JTextArea();
        info.setEditable(false);
        info.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        info.setText(
                "🎬 " + name + "\n\n" +
                "Director: " + director + "\n" +
                "Genre: " + genre + "\n" +
                "Duration: " + duration + " min\n" +
                "Rating: " + rating + "\n\n" +
                "Synopsis:\n" + synopsis
        );

        add(posterLabel, BorderLayout.WEST);
        add(new JScrollPane(info), BorderLayout.CENTER);
        setVisible(true);
    }
}
