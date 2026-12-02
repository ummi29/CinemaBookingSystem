
import java.io.Serializable;

public class Movie implements Serializable
{
    private static final long serialVersionUID = 1L;

    private String movieTitle;
    private String showTime;
    private String movieId;
    private String genre;
    private int duration;
    private double ticketPrice;
    private String rating;
    private int hallNo;

    // Constructor
    public Movie(String movieTitle, String showTime, String movieId,
                 String genre, int duration, double ticketPrice,
                 String rating, int hallNo)
    {
        this.movieTitle = movieTitle;
        this.showTime = showTime;
        this.movieId = movieId;
        this.genre = genre;
        this.duration = duration;
        this.ticketPrice = ticketPrice;
        this.rating = rating;
        this.hallNo = hallNo;
    }

    // Set movie information
    public void setMovie(String movieTitle, String showTime, String movieId,
                         String genre, int duration, double ticketPrice,
                         String rating, int hallNo)
    {
        this.movieTitle = movieTitle;
        this.showTime = showTime;
        this.movieId = movieId;
        this.genre = genre;
        this.duration = duration;
        this.ticketPrice = ticketPrice;
        this.rating = rating;
        this.hallNo = hallNo;
    }

    // Getter methods
    public String getMovieTitle()
    {
        return movieTitle;
    }

    public String getMovieID()
    {
        return movieId;
    }

    public String getShowTime()
    {
        return showTime;
    }

    public String getGenre()
    {
        return genre;
    }

    public int getDuration()
    {
        return duration;
    }

    public double getTicketPrice()
    {
        return ticketPrice;
    }

    public String getRating()
    {
        return rating;
    }

    public int getHallNo()
    {
        return hallNo;
    }

    // Display movie information
    @Override
    public String toString()
    {
        return "Movie ID: " + movieId +
               "\nMovie Title: " + movieTitle +
               "\nGenre: " + genre +
               "\nShowtime: " + showTime +
               "\nDuration: " + duration + " Minutes" +
               "\nTicket Price: RM " +
               String.format("%.2f", ticketPrice) +
               "\nRating: " + rating +
               "\nHall Number: " + hallNo;
    }
}
