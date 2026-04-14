package cinescope;

import java.io.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class SearchResultPage extends JFrame {

    public SearchResultPage(String searchType, String query) {
        setTitle("CineScope - Results for " + query);
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel resultsPanel = new JPanel(new GridLayout(0, 2, 20, 20)); // 2 columns
        resultsPanel.setBackground(Color.WHITE);
        resultsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        try {
            List<Movie> movies;

            if (searchType.equalsIgnoreCase("actor")) {
                movies = DatabaseHelper.getMoviesByActor(query);
            } else if (searchType.equalsIgnoreCase("director")) {
                movies = DatabaseHelper.getMoviesByDirector(query);
            } else {
                movies = DatabaseHelper.getMoviesByName(query);
            }

            // ✅ If no movies found
            if (movies == null || movies.isEmpty()) {
                JLabel noData = new JLabel("❌ No record found in database for: " + query, SwingConstants.CENTER);
                noData.setFont(new Font("SansSerif", Font.BOLD, 22));
                noData.setForeground(Color.RED);
                add(noData, BorderLayout.CENTER);
            } else {
                for (Movie m : movies) {
                    JPanel card = new JPanel(new BorderLayout(10, 10));
                    card.setBorder(BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                            BorderFactory.createEmptyBorder(10, 10, 10, 10)
                    ));
                    card.setBackground(Color.WHITE);

                    // ✅ Proper image path handling
                    String basePath = "C:/Users/sathw/eclipse-workspace/FilmographyApp/images/";
                    String relativePath = m.posterPath.replaceFirst("^images/", "");
                    String imagePath = basePath + relativePath;
                    System.out.println("Loading image from: " + imagePath);

                    JLabel posterLabel;
                    File imgFile = new File(imagePath);

                    if (imgFile.exists()) {
                        ImageIcon icon = new ImageIcon(imagePath);
                        if (icon.getIconWidth() > 0 && icon.getIconHeight() > 0) {
                            Image scaled = icon.getImage().getScaledInstance(220, 320, Image.SCALE_SMOOTH);
                            posterLabel = new JLabel(new ImageIcon(scaled));
                        } else {
                            System.out.println("⚠️ Invalid image: " + imagePath);
                            posterLabel = new JLabel("Invalid Image", SwingConstants.CENTER);
                        }
                    } else {
                        System.out.println("⚠️ Image not found: " + imagePath);
                        posterLabel = new JLabel("No Image", SwingConstants.CENTER);
                    }

                    posterLabel.setPreferredSize(new Dimension(220, 320));
                    posterLabel.setHorizontalAlignment(SwingConstants.CENTER);

                    // 🎬 Info panel
                    JPanel infoPanel = new JPanel();
                    infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
                    infoPanel.setOpaque(false);

                    JLabel titleLabel = new JLabel(m.Movie_name + " (" + m.Release_date + ")", SwingConstants.LEFT);
                    titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
                    JLabel dirLbl = new JLabel("Director: " + m.Director);
                    JLabel genLbl = new JLabel("Genre: " + m.Genre);
                    JLabel durLbl = new JLabel("Duration: " + m.Duration_in_min + " min");
                    JLabel rateLbl = new JLabel("Rating: " + m.Rating);

                    infoPanel.add(titleLabel);
                    infoPanel.add(dirLbl);
                    infoPanel.add(genLbl);
                    infoPanel.add(durLbl);
                    infoPanel.add(rateLbl);

                    // 📝 Synopsis (only for movie search)
                    if (searchType.equalsIgnoreCase("movie") && m.synopsis != null && !m.synopsis.isEmpty()) {
                        JTextArea synopsis = new JTextArea("\n" + m.synopsis);
                        synopsis.setLineWrap(true);
                        synopsis.setWrapStyleWord(true);
                        synopsis.setEditable(false);
                        synopsis.setBackground(new Color(250, 250, 250));
                        synopsis.setFont(new Font("SansSerif", Font.PLAIN, 14));
                        synopsis.setBorder(BorderFactory.createTitledBorder("Synopsis"));
                        infoPanel.add(synopsis);
                    }

                    card.add(posterLabel, BorderLayout.WEST);
                    card.add(infoPanel, BorderLayout.CENTER);
                    resultsPanel.add(card);
                }

                // ✅ Only add scrollPane when results exist
                JScrollPane scrollPane = new JScrollPane(resultsPanel);
                scrollPane.getVerticalScrollBar().setUnitIncrement(16);
                add(scrollPane, BorderLayout.CENTER);
            }

        } catch (Exception e) {
            e.printStackTrace();
            JLabel error = new JLabel("⚠ Error loading results from database.", SwingConstants.CENTER);
            error.setFont(new Font("SansSerif", Font.BOLD, 20));
            error.setForeground(Color.RED);
            add(error, BorderLayout.CENTER);
        }

        setVisible(true);
    }
}
