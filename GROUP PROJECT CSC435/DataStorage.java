
import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

public class DataStorage {

    private ArrayList<Movie> movieList;
    private ArrayList<Hall> hallList;
    private HashMap<String, String> posterPaths;

    private final String FILE_NAME = "cinema_data.dat";

    // Constructor
    public DataStorage() {

        movieList = new ArrayList<>();
        hallList = new ArrayList<>();
        posterPaths = new HashMap<>();

        loadData();

        // Create default halls if no hall data is saved
        if (hallList.isEmpty()) {
            createDefaultHalls();
            saveData();
        }
    }

    // Create six cinema halls
    private void createDefaultHalls() {

        hallList.add(new Hall(1, "Standard", 100));
        hallList.add(new Hall(2, "VIP", 50));
        hallList.add(new Hall(3, "Standard", 100));
        hallList.add(new Hall(4, "Standard", 100));
        hallList.add(new Hall(5, "VIP", 50));
        hallList.add(new Hall(6, "VIP", 50));
    }

    // Save all data
    public void saveData() {

        try (ObjectOutputStream output =
                new ObjectOutputStream(
                    new FileOutputStream(FILE_NAME))) {

            output.writeObject(movieList);
            output.writeObject(hallList);
            output.writeObject(posterPaths);

            System.out.println("Cinema data saved successfully.");

        } catch (IOException e) {

            System.out.println(
                "Error saving data: " + e.getMessage()
            );
        }
    }

    // Load all data
    @SuppressWarnings("unchecked")
    public void loadData() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream input =
                new ObjectInputStream(
                    new FileInputStream(FILE_NAME))) {

            movieList = (ArrayList<Movie>) input.readObject();
            hallList = (ArrayList<Hall>) input.readObject();
            posterPaths = (HashMap<String, String>) input.readObject();

            System.out.println("Cinema data loaded successfully.");

        } catch (IOException | ClassNotFoundException e) {

            System.out.println(
                "Error loading data: " + e.getMessage()
            );
        }
    }

    // Add movie
    public void addMovie(Movie movie) {

        if (movie != null) {
            movieList.add(movie);
            saveData();
        }
    }

    // Get movie list
    public ArrayList<Movie> getMovieList() {
        return movieList;
    }

    // Get hall list
    public ArrayList<Hall> getHallList() {
        return hallList;
    }

    // Get HallBooking object
    public HallBooking getHallBooking() {
        return new HallBooking(hallList);
    }

    // Add hall
    public void addHall(Hall hall) {

        if (hall != null) {
            hallList.add(hall);
            saveData();
        }
    }

    // Save poster path
    public void savePosterPath(String movieID, String imagePath) {

        if (movieID != null && imagePath != null) {
            posterPaths.put(movieID, imagePath);
            saveData();
        }
    }

    // Get poster path
    public String getPosterPath(String movieID) {
        return posterPaths.get(movieID);
    }

    // Get all poster paths
    public HashMap<String, String> getPosterPaths() {
        return posterPaths;
    }

    // Remove movie
    public void removeMovie(String movieID) {

        for (int i = 0; i < movieList.size(); i++) {

            if (movieList.get(i).getMovieID().equals(movieID)) {

                movieList.remove(i);
                posterPaths.remove(movieID);

                saveData();
                break;
            }
        }
    }

    // Clear all data
    public void clearData() {

        movieList.clear();
        hallList.clear();
        posterPaths.clear();

        createDefaultHalls();

        saveData();
    }
}
