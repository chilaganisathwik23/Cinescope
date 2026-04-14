package cinescope;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper {

    // ✅ Use your existing connection method if you already have one
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/sathwik", "root", "s@thwik23"
        );
    }

    // 🎭 Search movies by actor
    public static List<Movie> getMoviesByActor(String actorName) {
        List<Movie> list = new ArrayList<>();
        
        String sql = "SELECT m.* FROM movies m " +
                     "JOIN roles r ON m.movie_id = r.movie_id " +
                     "JOIN actors a ON r.actor_id = a.actor_id " +
                     "WHERE a.Name LIKE ?";
        
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + actorName + "%");
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                list.add(mapMovie(rs));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return list;
    }


    // 🎬 Search movies by director
    public static List<Movie> getMoviesByDirector(String directorName) {
        List<Movie> movies = new ArrayList<>();
        String query = "SELECT * FROM movies WHERE Director = ?";

        try (Connection conn = getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setString(1, directorName);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) movies.add(mapMovie(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return movies;
    }
 // 🔹 Get movies by movie name (used when user searches by movie title)
    public static List<Movie> getMoviesByName(String movieName) {
        List<Movie> movies = new ArrayList<>();

        String sql = "SELECT * FROM movies WHERE Movie_name LIKE ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, "%" + movieName + "%");
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                movies.add(mapMovie(rs)); // reuses your existing mapping method
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return movies;
    }


    // 🎥 Search by movie title (for synopsis)
    public static Movie getMovieByTitle(String movieName) {
        Movie movie = null;
        String query = "SELECT * FROM movies WHERE Movie_name = ?";
        try (Connection conn = getConnection();
             PreparedStatement pst = conn.prepareStatement(query)) {
            pst.setString(1, movieName);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) movie = mapMovie(rs);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return movie;
    }

    // 🧩 Helper to map result set into Movie object
    private static Movie mapMovie(ResultSet rs) throws SQLException {
        Movie movie = new Movie();
        movie.movie_id = rs.getInt("movie_id");
        movie.Movie_name = rs.getString("Movie_name");
        movie.Duration_in_min = rs.getInt("Duration_in_min");
        movie.Release_date = rs.getString("Release_date");
        movie.Director = rs.getString("Director");
        movie.Genre = rs.getString("Genre");
        movie.Rating = rs.getString("Rating");
        movie.posterPath = rs.getString("poster_path"); // ✅ use exact DB column name
        movie.synopsis = rs.getString("synopsis");
        return movie;
    }

    }

