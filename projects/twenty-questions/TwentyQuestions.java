
import java.util.Scanner;

public class TwentyQuestions {

    private static Scanner scan = new Scanner(System.in);


    public static boolean ask (String a) {
        System.out.println(a + " (y/n)");
        String answer = scan.nextLine();
        return answer.equals("y");
    }

    public static void main(String[] args) {

        System.out.println("\n\nLet's play 20 questions. Choose an animal and I will try to guess it!");

        if (ask("Is it a mammal?")) {
            if (ask("Is it a pet?")) {
                if (ask("Does it live in an encloser most of the time?")) {
                    if (ask("Does it have feathers?")) {
                        System.out.println("I guess a parrot! Click on run to play again.");
                    } else {
                        System.out.println("I guess a guinea pig! Click on run to play again.");
                    }
                } else {
                    if (ask("Does it need to be walked?")) {
                        System.out.println("I guess a dog! Click on run to play again.");
                    } else {
                        System.out.println("I guess a cat! Click on run to play again.");
                    }
                }
            } else {
                if (ask("Does it live in the water?")) {
                    if (ask("Does it live in the ocean?")) {
                        System.out.println("I guess a dolphin! Click on run to play again.");
                    } else {
                        System.out.println("I guess a platypus! Click on run to play again.");
                    }
                } else {
                    if (ask("Does it live in the desert?")) {
                        System.out.println("I guess a camal! Click on run to play again.");
                    } else {
                        System.out.println("I guess a wolf! Click on run to play again.");
                    }
                }
            }
        } else { // not a mammal
            if (ask("Does it live in the water?")) {
                if (ask("Is it big?")) {
                    if (ask("Is it deadly?")) {
                        System.out.println("I guess a crocodile! Click on run to play again.");
                    } else {
                        System.out.println("I guess a turtle! Click on run to play again.");
                    }
                } else {
                    if (ask("Is it a crustation?")) {
                        System.out.println("I guess a crab! Click on run to play again.");
                    } else {
                        System.out.println("I guess a fish! Click on run to play again.");
                    }
                }
            } else {
                if (ask("Is it a repltile?")) {
                    if (ask("Does it have feet?")) {
                        System.out.println("I guess a lizard! Click on run to play again.");
                    } else {
                        System.out.println("I guess a snake! Click on run to play again.");
                    }
                } else {
                    if (ask("Is it a insect?")) {
                        System.out.println("I guess a beattle! Click on run to play again.");
                    } else {
                        System.out.println("I guess a frog! Click on run to play again.");
                    }
                }
            }
        }
    }
}
