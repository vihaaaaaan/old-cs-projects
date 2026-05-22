
import java.util.ArrayList;

public class Biker {

    private Campsite location;
    private ArrayList<Food> meals = new ArrayList<>();

    public Biker(Campsite start) {
        location = start;
    }

    public String getLocationName() {
        return location.getDescription();
    }

    public Campsite getLocation() {
        return location;
    }

    public void addMeal(String name) {
        meals.add(new Food(name));
    }

    public int getNumMeals() {
        return meals.size();
    }

    public String takeMeal() {
        String a = "";
        int b = (int) (Math.random() * 2);
        if (b == 1) {
            if (meals.size() - this.getLocation().getAnimal().getMealsEaten() < 1) {
                return "The "+this.getLocation().getAnimal().getName()+" took the rest of your food. No more meals left, Game Over";
            } else {
                a = meals.get(meals.size() - 1).getName();
                meals.remove(meals.size() - 1);
                for (int i = 1; i < this.getLocation().getAnimal().getMealsEaten(); i++) {
                    a += " and " + meals.get(meals.size() - 1).getName();
                    meals.remove(meals.size() - 1);

                }
                return "The " + this.getLocation().getAnimal().getName() + " ate your " + a + ".";
            }
        } else {
            return "No animals took your food!";
        }
    }

    public void bikeTo(Campsite location) {
        this.location = location;
    }

}
