package cinescope;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainMenu extends JFrame {

    private String searchType = ""; // actor, director, movie
    private JTextField searchField;

    public MainMenu() {
        setTitle("CineScope - Main Menu");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(245, 245, 245));

        // 🎬 Header
        JLabel header = new JLabel("🎬 What would you like to do?", SwingConstants.CENTER);
        header.setFont(new Font("SansSerif", Font.BOLD, 26));
        header.setBorder(BorderFactory.createEmptyBorder(40, 10, 40, 10));
        add(header, BorderLayout.NORTH);

        // 🔹 Center buttons
        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 0, 30));
        centerPanel.setOpaque(false);

        JButton actorBtn = new JButton("🎭 Search Movies of Heroes");
        JButton directorBtn = new JButton("🎬 Search Movies of Directors");
        JButton movieBtn = new JButton("🎞️ Ask About a Movie");

        for (JButton btn : new JButton[]{actorBtn, directorBtn, movieBtn}) {
            btn.setFont(new Font("SansSerif", Font.PLAIN, 22));
            btn.setFocusPainted(false);
            btn.setBackground(Color.WHITE);
            btn.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1),
                    BorderFactory.createEmptyBorder(10, 20, 10, 20)
            ));
        }

        centerPanel.add(actorBtn);
        centerPanel.add(directorBtn);
        centerPanel.add(movieBtn);
        add(centerPanel, BorderLayout.CENTER);

        // 🔎 Search area
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 15));
        searchPanel.setOpaque(false);

        JLabel searchLabel = new JLabel("🔍 Search:");
        searchLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        searchField = new JTextField(30);
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 18));
        JButton searchBtn = new JButton("Search");
        searchBtn.setFont(new Font("SansSerif", Font.BOLD, 16));

        JButton backBtn = new JButton("↩ Back");
        JButton exitBtn = new JButton("❌ Exit");
        backBtn.setFont(new Font("SansSerif", Font.PLAIN, 16));
        exitBtn.setFont(new Font("SansSerif", Font.PLAIN, 16));

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        searchPanel.add(backBtn);
        searchPanel.add(exitBtn);

        add(searchPanel, BorderLayout.SOUTH);

        // 🎯 Button actions
        actorBtn.addActionListener(e -> {
            searchType = "actor";
            JOptionPane.showMessageDialog(this, "You choose to search by Hero Name.");
        });

        directorBtn.addActionListener(e -> {
            searchType = "director";
            JOptionPane.showMessageDialog(this, "You choose to search by Director Name.");
        });

        movieBtn.addActionListener(e -> {
            searchType = "movie";
            JOptionPane.showMessageDialog(this, "You choose to search by Movie Name.");
        });

        // ✅ FIX: Properly call performSearch with both parameters
        searchBtn.addActionListener(e -> {
            String query = searchField.getText().trim();

            if (searchType.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please choose whether to search by Hero, Director, or Movie first.");
                return;
            }

            performSearch(searchType, query);
        });

        exitBtn.addActionListener(e -> System.exit(0));
        backBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Back button pressed!"));

        setVisible(true);
    }

    // ✅ Perform search based on type and query
    private void performSearch(String searchType, String query) {
        if (query.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a search term.");
            return;
        }

        try {
            if (searchType.equalsIgnoreCase("movie")) {
                new SearchResultPage("movie", query);
            } else if (searchType.equalsIgnoreCase("actor")) {
                new SearchResultPage("actor", query);
            } else if (searchType.equalsIgnoreCase("director")) {
                new SearchResultPage("director", query);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "⚠️ Error while searching: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainMenu::new);
    }
}
