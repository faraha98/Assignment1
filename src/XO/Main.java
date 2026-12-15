package XO;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose game mode:");
        System.out.println("1 - Self Game (Computer vs Computer)");
        System.out.println("2 - User Game (You vs Computer)");

        int choice = 0;
        while (choice != 1 && choice != 2) {
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            } else {
                scanner.next();
            }
            if (choice != 1 && choice != 2) {
                System.out.println("Please enter 1 or 2:");
            }
        }

        Game game;
        if (choice == 1) {
            game = new SelfGame();
        } else {
            game = new UserGame(scanner);
        }

        game.startGame();

        if (game.getWinner() != null) {
            System.out.println("Game Over! The winner is: " + game.getWinner());
        } else {
            System.out.println("Game Over! It's a tie.");
        }

        scanner.close();
    }
}