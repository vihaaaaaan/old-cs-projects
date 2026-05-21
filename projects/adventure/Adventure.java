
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
        //finish adding meals

        boolean gameOver = false;

        Scanner input = new Scanner(System.in);

        while (!gameOver) {
            System.out.print("You see a computer screen and an almost empty Java file.\n\n> ");
            String command = input.nextLine();
            if (command.equalsIgnoreCase("write code")) {
                System.out.println("\nA masterpiece! You win!\n");
            } else {
                System.out.println("\nSorry, you are eaten by a troll. Game over.\n");
                gameOver = true;
            }
        }
        input.close();
    }
}
