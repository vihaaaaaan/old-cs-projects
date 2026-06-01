
import java.util.ArrayList;

public class Biker {

    private Campsite location;
    private ArrayList<Food> meals = new ArrayList<>();
    private int hit = 100;

    public Biker(Campsite start) {
        location = start;
    }

    public int getHit() {
        return hit;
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
        Animal animal = this.getLocation().getAnimal();
        if (animal != null) {
            if (b == 1) {
                if (meals.size() - animal.getMealsEaten() < 1) {
                    return "The " + animal.getName() + " took the rest of your food. No more meals left, Game Over";
                } else {
                    a = meals.get(meals.size() - 1).getName();
                    meals.remove(meals.size() - 1);
                    for (int i = 1; i < animal.getMealsEaten(); i++) {
                        a += " and " + meals.get(meals.size() - 1).getName();
                        meals.remove(meals.size() - 1);

                    }
                    return "The " + animal.getName() + " ate your " + a + ".";
                }
            } else {
                return "No animals took your food!";
            }
        } else {
            return "No animals took your food!";
        }
    }

    public String snatchBack() {
        Animal animal = this.getLocation().getAnimal();
        String a = "";
        Food[] ogMeals = { new Food("chili"), new Food("pasta"), new Food("chicken"), new Food("oatmeal"),
                new Food("salami"), new Food("soup") };
        int b = (int) (Math.random() * 2);
        int c = (int) (Math.random() * animal.getChanceDeath());
        if (c == 0) {
            if (hit - animal.getDamage() > 1) {
                hit -= animal.getDamage();
                return "While trying to get your food back the " + animal.getName()
                        + " attacked you and you lost health. It took " + animal.getDamage() + " hitpoints.";
            } else {
                return "While trying to get your food back the " + animal.getName()
                        + " attacked and killed you. Game Over :(";
            }
        }
        if (b == 0) {
            a = ogMeals[ogMeals.length - 1].getName();
            meals.add(ogMeals[ogMeals.length - 1]);
            for (int i = ogMeals.length - 2; i >= ogMeals.length - (animal.getMealsEaten()); i--) {
                a += " and " + ogMeals[i].getName();
                meals.add(ogMeals[i]);
            }
            return "You got back your " + a + ".";
        } else {
            return "You did not succesfully get your food back";
        }
    }

    public void bikeTo(Campsite location) {
        this.location = location;
    }

}
