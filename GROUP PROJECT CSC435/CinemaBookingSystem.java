
import javax.swing.*;
import java.util.ArrayList;

public class CinemaBookingSystem {

    // Shared movie list
    private ArrayList<Movie> movieList;

    // Data storage
    private DataStorage dataStorage;

    // Main homepage
    private HomePageGUI homePage;

    // Hall information
    private ArrayList<Hall> hallList;
    private HallBooking hallBooking;

    // Constructor
    public CinemaBookingSystem() {

        // Create DataStorage object
        dataStorage = new DataStorage();

        // Load saved movie list
        movieList = dataStorage.getMovieList();

        // Add sample movies if there are no saved movies
        if (movieList.isEmpty()) {

            movieList.add(new Movie(
                "Avengers: Endgame", "10:00 AM",
                "MV001", "Action", 181,
                18.00, "PG-13", 2
            ));

            movieList.add(new Movie(
                "Inside Out 2", "1:00 PM",
                "MV002", "Animation", 96,
                15.00, "PG", 1
            ));

            movieList.add(new Movie(
                "The Conjuring", "4:00 PM",
                "MV003", "Horror", 112,
                20.00, "R", 5
            ));

            // Save sample movies
            dataStorage.saveData();
        }

        // Get saved hall information
        hallList = dataStorage.getHallList();

        // Connect HallBooking with hall list
        hallBooking = new HallBooking(hallList);

        // Open homepage
        openHomePage();
    }

    // Open homepage
    private void openHomePage() {

        homePage = new HomePageGUI(movieList, hallBooking);

        homePage.setVisible(true);
    }

    // Get movie list
    public ArrayList<Movie> getMovieList() {
        return movieList;
    }

    // Get hall list
    public ArrayList<Hall> getHallList() {
        return hallList;
    }

    // Get HallBooking
    public HallBooking getHallBooking() {
        return hallBooking;
    }

    // Get DataStorage
    public DataStorage getDataStorage() {
        return dataStorage;
    }

    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new CinemaBookingSystem();
        });
    }
}
