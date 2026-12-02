
import java.io.Serializable;

public class FoodNBeverage implements Serializable {

    private static final long serialVersionUID = 1L;

    // Attributes
    private String food;
    private String drink;
    private String combo;
    private double price;
    private String imagePath;

    // Constructor
    public FoodNBeverage(String food, String drink, String combo,
                         double price, String imagePath) {

        this.food = food;
        this.drink = drink;
        this.combo = combo;
        this.price = price;
        this.imagePath = imagePath;
    }

    // Mutator method
    public void setFoodNBeverage(String food, String drink,
                                 String combo, double price,
                                 String imagePath) {

        this.food = food;
        this.drink = drink;
        this.combo = combo;
        this.price = price;
        this.imagePath = imagePath;
    }

    // Accessor methods
    public String getFood() {
        return food;
    }

    public String getDrink() {
        return drink;
    }

    public String getCombo() {
        return combo;
    }

    public double getPrice() {
        return price;
    }

    public String getImagePath() {
        return imagePath;
    }

    @Override
    public String toString() {
        return "Food: " + food +
               "\nDrink: " + drink +
               "\nCombo: " + combo +
               "\nPrice: RM " + String.format("%.2f", price);
    }
}
