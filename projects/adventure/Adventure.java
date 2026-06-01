
import java.util.*;

public class Adventure {

    public static void main(String[] args) {
        int nights = 0;

        Animal fox = new Animal("fox", 2, 3, 60);
        Animal bear = new Animal("bear", 3, 2, 90);
        Animal squirrel = new Animal("squirrel", 1, 8, 10);
        Animal bird = new Animal("bird", 1, 6, 15);
        Animal raccoon = new Animal("raccoon", 2, 4, 35);
        Animal chipmunk = new Animal("chipmunk", 1, 10, 8);
        Animal bobcat = new Animal("bobcat", 2, 4, 35);
        Animal snake = new Animal("snake", 1, 3, 70);

        Campsite pointReyes = new Campsite("Point Reyes Coast Camp", bird);
        Campsite samuelP = new Campsite("Samuel P. Taylor Camp", bear);
        Campsite portola = new Campsite("Portola camp", squirrel);
        Campsite china = new Campsite("China camp", fox);
        Campsite pantoll = new Campsite("Pantoll Mt. Tam Camp");
        Campsite francis = new Campsite("Francis Beach Camp", chipmunk);
        Campsite haypress = new Campsite("Haypress Camp", raccoon);
        Campsite chabot = new Campsite("Chabot Camp");
        Campsite olema = new Campsite("Olema Camp", snake);
        Campsite castle = new Campsite("Castle Rock Camp", bobcat);
        Campsite moon = new Campsite("Half Moon Bay Camp");
        Campsite creekside = new Campsite("Creek Side Camp");
        Campsite oak = new Campsite("Live Oak Camp");

        pointReyes.addRoute("north", samuelP);
        samuelP.addRoute("south", pointReyes);

        pointReyes.addRoute("east", portola);
        portola.addRoute("west", pointReyes);

        pointReyes.addRoute("west", china);
        china.addRoute("east", pointReyes);

        samuelP.addRoute("west", pantoll);
        pantoll.addRoute("east", samuelP);

        samuelP.addRoute("north", francis);
        francis.addRoute("south", samuelP);

        portola.addRoute("east", haypress);
        haypress.addRoute("west", portola);

        portola.addRoute("north", chabot);
        chabot.addRoute("south", portola);

        china.addRoute("west", olema);
        olema.addRoute("east", china);

        china.addRoute("north", castle);
        castle.addRoute("south", china);

        olema.addRoute("west", moon);
        moon.addRoute("east", olema);

        castle.addRoute("north", oak);
        oak.addRoute("south", castle);

        chabot.addRoute("north", creekside);
        creekside.addRoute("south", chabot);

        Biker biker = new Biker(pointReyes);

        biker.addMeal("chili");
        biker.addMeal("pasta");
        biker.addMeal("chicken");
        biker.addMeal("oatmeal");
        biker.addMeal("salami");
        biker.addMeal("soup");

        boolean gameOver = false;

        Scanner input = new Scanner(System.in);

        String a = "";

        while (!gameOver) {
            if (nights == 30) {
                System.out.println("Congradulations!, You survived 30 nights! Game Over");
                break;
            }
            System.out.println(
                    "You are at " + biker.getLocationName() + ". You have " + biker.getNumMeals() + " meals left.");
            System.out.println(biker.getLocation().getRoutes());
            System.out.println("To move locations type go and then the direction of the camp you want to go.");
            System.out.println("You have " + biker.getHit() + " hitpoints.");
            System.out.println("Your goal is to survive 30 nights. So far you have survived " + nights + " nights.");
            System.out.print("> ");
            String command = input.nextLine();
            if (command.toLowerCase().startsWith("go")) {
                String direction = command.substring(command.indexOf(" ") + 1);
                Campsite next = biker.getLocation().inDirection(direction);
                if (next != null) {
                    biker.bikeTo(next);
                    nights++;
                    a = biker.takeMeal();
                    if (a.substring(a.length() - 4).equals("Over")) {
                        System.out.println(a + ". You survived " + nights + " nights.");
                        break;
                    }
                    System.out.println(a);
                    if (!(a.equals("No animals took your food!"))) {
                        System.out.println("You have " + biker.getNumMeals() + " meals left.");
                        System.out.println("Do you want to try to get your food back?");
                        System.out.println("Type yes or no");
                        System.out.print("> ");
                        command = input.nextLine();
                        if (command.equals("yes")) {
                            a = biker.snatchBack();
                            System.out.println(a);
                            if (a.substring(a.length() - 1).equals("(")) {
                                System.out.println("You survived " + nights + " nights.");
                                break;
                            }
                        }
                    }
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
