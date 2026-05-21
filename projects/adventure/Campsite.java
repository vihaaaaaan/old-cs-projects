
import java.util.ArrayList;

public class Campsite {

    private ArrayList<Route> routes = new ArrayList<>();
    private Animal animal;
    private String description;

    public Campsite(String description, Animal animal) {
        this.description = description;
        this.animal=animal;
    }

    public void addRoute(String direction, Campsite campsite) {
        routes.add(new Route(direction, campsite));
    }

    public String getDescription() {
        return description;
    }

    public Animal getAnimal(){
        return animal;
    }

    public Campsite inDirection(String direction) {
    for (Route d: routes) {
      if (d.direction().equals(direction)) {
        return d.campsite();
      }
    }
    return null;
  }

}
