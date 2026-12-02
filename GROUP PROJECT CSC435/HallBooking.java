
import java.util.ArrayList;

public class HallBooking {

    private ArrayList<Hall> hallList;

    public HallBooking(ArrayList<Hall> hallList) {
        this.hallList = hallList;
    }

    // Find hall using movie's assigned hall number
    public Hall findHall(Movie movie) {

        if (movie == null) {
            return null;
        }

        for (Hall hall : hallList) {

            if (hall.getHallNo() == movie.getHallNo()) {
                return hall;
            }
        }

        return null;
    }

    // Display hall information for selected movie
    public String getHallDetails(Movie movie) {

        Hall hall = findHall(movie);

        if (hall == null) {
            return "Hall information unavailable.";
        }

        return "Hall Number: " + hall.getHallNo() +
               "\nHall Type: " + hall.getHallType() +
               "\nCapacity: " + hall.getCapacity();
    }

    public ArrayList<Hall> getHallList() {
        return hallList;
    }
}
