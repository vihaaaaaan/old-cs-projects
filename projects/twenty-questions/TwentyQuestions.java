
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
                System.out.println("Does it live in an encloser most of the time? (y/n)");
                answer = scan.nextLine();
                if (answer.equals("y")) {
                    System.out.println("Does it have feathers? (y/n)");
                    answer = scan.nextLine();
                    if (answer.equals("y")) {
                        System.out.println("I guess a parrot! Click on run to play again.");
                    } else {
                        System.out.println("I guess a guinea pig! Click on run to play again.");
                    }
                } else {
                    System.out.println("Does it need to be walked? (y/n)");
                    answer = scan.nextLine();
                    if (answer.equals("y")) {
                        System.out.println("I guess a dog! Click on run to play again.");
                    } else {
                        System.out.println("I guess a cat! Click on run to play again.");
                    }
                }
            } else {
                System.out.println("Does it live in the water? (y/n)");
                answer = scan.nextLine();
                if (answer.equals("y")) {
                    System.out.println("Does it live in the ocean? (y/n)");
                    answer = scan.nextLine();
                    if (answer.equals("y")) {
                        System.out.println("I guess a dolphin! Click on run to play again.");
                    } else {
                        System.out.println("I guess a platypus! Click on run to play again.");
                    }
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
                    System.out.println("Is it a crustation? (y/n)");
                    answer = scan.nextLine();
                    if (answer.equals("y")) {
                        System.out.println("I guess a crab! Click on run to play again.");
                    } else {
                        System.out.println("I guess a fish! Click on run to play again.");
                    }
                }
            } else {
                System.out.println("Is it a repltile? (y/n)");
                answer = scan.nextLine();
                if (answer.equals("y")) {
                    System.out.println("Does it have feet? (y/n)");
                    answer = scan.nextLine();
                    if (answer.equals("y")) {
                        System.out.println("I guess a lizard! Click on run to play again.");
                    } else {
                        System.out.println("I guess a snake! Click on run to play again.");
                    }
                } else {
                    System.out.println("Is it a insect? (y/n)");
                    answer = scan.nextLine();
                    if (answer.equals("y")) {
                        System.out.println("I guess a beattle! Click on run to play again.");
                    } else {
                        System.out.println("I guess a frog! Click on run to play again.");
                    }
                }
            }
        }
    }
}
