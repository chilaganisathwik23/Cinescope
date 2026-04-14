package cinescope;

public class Movie {
    public int movie_id;
    public String Movie_name;
    public int Duration_in_min;
    public String Release_date;
    public String Director;
    public String Genre;
    public String Rating;
    public String posterPath;
    public String synopsis;
  

    @Override
    public String toString() {
        return Movie_name + " (" + Release_date + ")";
    }
}
