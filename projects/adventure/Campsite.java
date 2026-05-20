
import java.util.ArrayList;

public class Campsite {

    private ArrayList<Route> routes = new ArrayList<>();
    private String description;

    public Campsite(String description) {
        this.description = description;
    }

    public void addRoute(String direction, Campsite campsite) {
        routes.add(new Route(direction, campsite));
    }

    public String getDescription() {
        return description;
    }

}
