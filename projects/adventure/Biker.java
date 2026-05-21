
import java.util.ArrayList;

public class Biker {

    private Campsite location;
    private ArrayList<Food> meals = new ArrayList<>();

    public Biker(Campsite start) {
        location = start;
    }

    public Campsite location() {
        return location;
    }

    public void addMeal(String name) {
        meals.add(new Food(name));
    }

    public String takeMeal() {
        String a = "";
        if (meals.size() < 1) {
            return "No more meals, Game Over";
        } else {
            a = meals.get(meals.size() - 1).getName();
            meals.remove(meals.size() - 1);
            return "The animal ate your " + a + ".";
        }
    }

    public void bikeTo(Campsite location) {
        this.location = location;
        System.out.println(location.getDescription());
    }
}
