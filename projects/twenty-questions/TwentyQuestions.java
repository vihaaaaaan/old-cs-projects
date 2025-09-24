
import java.util.Scanner;

public class TwentyQuestions {

    public static void main(String[] args) {

        System.out.println("\n\nLet's play 20 questions. Choose an animal and I will try to guess it!");
        Scanner scan = new Scanner(System.in);

        System.out.println("Is it a mammal (y/n)?");
        String answer = scan.nextLine();
        if (answer.equals("y")) {
            System.out.println("Is it a pet (y/n)?");
            answer = scan.nextLine();
            if (answer.equals("y")) {
                System.out.println("Do you need to walk it? (y/n)");
                answer = scan.nextLine();
                if (answer.equals("y")) {
                    System.out.println("I guess a dog! Click on run to play again.");
                } else {
                    System.out.println("I guess a cat! Click on run to play again.");
                }
            } else {
                System.out.println("Does it live in the water? (y/n)");
                answer = scan.nextLine();
                if (answer.equals("y")) {
                    System.out.println("I guess a dolphin! Click on run to play again.");
                } else {
                    System.out.println("Does it live in the desert? (y/n)");
                    answer = scan.nextLine();
                    if (answer.equals("y")) {
                        System.out.println("I guess a camal! Click on run to play again.");
                    } else {
                        System.out.println("I guess a wolf! Click on run to play again.");
                    }
                }
            }
        } else { // not a mammal
            System.out.println("Does it live in the water? (y/n)");
            answer = scan.nextLine();
            if (answer.equals("y")) {
                System.out.println("Is it big? (y/n)");
                answer = scan.nextLine();
                if (answer.equals("y")) {
                    System.out.println("Is it deadly? (y/n)");
                    answer = scan.nextLine();
                    if (answer.equals("y")) {
                        System.out.println("I guess a crocodile! Click on run to play again.");
                    } else {
                        System.out.println("I guess a turtle! Click on run to play again.");
                    }
                } else {
                    System.out.println("I guess a fish! Click on run to play again.");
                }
            } else {
                System.out.println("I guess a frog! Click on run to play again.");
            }
        }
    }
}
