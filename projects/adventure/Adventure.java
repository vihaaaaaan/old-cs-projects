
import java.util.*;

public class Adventure {

    public static void main(String[] args) {
        Animal fox = new Animal("fox", 2);
        Animal bear = new Animal("bear", 3);
        Animal squirrel = new Animal("squirrel", 1);
        Animal bird = new Animal("bird", 1);

        Campsite pointReyes = new Campsite("Point Reyes Coast Camp", bird);
        Campsite samuelP = new Campsite("Samuel P. Taylor Camp", bear);
        Campsite portola = new Campsite("Portola camp", squirrel);
        Campsite china = new Campsite("China camp", fox);

        pointReyes.addRoute("north", samuelP);
        samuelP.addRoute("south", pointReyes);

        pointReyes.addRoute("east", portola);
        portola.addRoute("west", pointReyes);

        pointReyes.addRoute("west", china);
        china.addRoute("east", pointReyes);

        Biker biker = new Biker(pointReyes);

        biker.addMeal("chili");
        biker.addMeal("pasta");
        biker.addMeal("chicken");
        biker.addMeal("oatmeal");
        biker.addMeal("salami");
        biker.addMeal("soup");

        boolean gameOver = false;

        Scanner input = new Scanner(System.in);

        while (!gameOver) {
            System.out.println("You are at " + biker.getLocationName() + ". You have " + biker.getNumMeals() + " meals left.");
            System.out.println(biker.getLocation().getRoutes());
            String command = input.nextLine();
            if (command.toLowerCase().startsWith("go")) {
                String direction = command.substring(command.indexOf(" ") + 1);
                Campsite next = biker.getLocation().inDirection(direction);
                if (next != null) {
                    biker.bikeTo(next);
                    biker.takeMeal();
                    //finish this
                } else {
                    System.out.println("No campsite to the " + direction);
                }
            } else if (command.equalsIgnoreCase("quit")) {
                gameOver = true;
            } else {
                System.out.println("Don't know how to " + command);
            }
        }
        input.close();
    }

}
