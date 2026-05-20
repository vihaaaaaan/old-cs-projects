
public class Route {

    private String direction;
    private Campsite campsite;

    public Route(String direction, Campsite campsite) {
        this.direction = direction;
        this.campsite = campsite;
    }

    public String direction() {
        return direction;
    }

    public Campsite campsite() {
        return campsite;
    }
}
