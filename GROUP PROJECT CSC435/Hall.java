import java.io.Serializable;

public class Hall implements Serializable {

    private static final long serialVersionUID = 1L;
    private int hallNo;
    private String hallType;
    private int capacity;

    public Hall(int hallNo, String hallType, int capacity) {
        this.hallNo = hallNo;
        this.hallType = hallType;
        this.capacity = capacity;
    }

    public int getHallNo() {
        return hallNo;
    }

    public String getHallType() {
        return hallType;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setHallType(String hallType) {
        this.hallType = hallType;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return "Hall " + hallNo +
               "\nHall Type: " + hallType +
               "\nCapacity: " + capacity;
    }
}
