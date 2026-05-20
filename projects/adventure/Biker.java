
public class Biker {

    private Campsite location;
    private ArrayList<Food> meals;

    public Biker(Campsite start) {
        location = start;
        meals = new ArrayList<>();
    }

    public Campsite location() {
        return location;
    }

    public void bikeTo(Campsite location) {
        this.location = location;
    }
}
