import java.util.Random;

public class SnakeAndLadderTwoPlayer {
    public static void main(String[] args) {
        Random random = new Random();
        int p1 = 0;
        int p2 = 0;
        int currentPlayer = 1;

        while (p1 != 100 && p2 != 100) {
            int dice = random.nextInt(6) + 1;
            int option = random.nextInt(3);

            if (currentPlayer == 1) {
                int oldPosition = p1;

                if (option == 0) {
                    System.out.println("Player 1: No Play");
                } else if (option == 1) {
                    p1 += dice;
                    System.out.println("Player 1: Ladder");
                } else {
                    p1 -= dice;
                    System.out.println("Player 1: Snake");
                }

                if (p1 > 100) {
                    p1 = oldPosition;
                }
                if (p1 < 0) {
                    p1 = 0;
                }

                System.out.println("Player 1 Position: " + p1);

                if (p1 == 100) {
                    break;
                }

                if (option != 1) {
                    currentPlayer = 2;
                }
            } else {
                int oldPosition = p2;

                if (option == 0) {
                    System.out.println("Player 2: No Play");
                } else if (option == 1) {
                    p2 += dice;
                    System.out.println("Player 2: Ladder");
                } else {
                    p2 -= dice;
                    System.out.println("Player 2: Snake");
                }

                if (p2 > 100) {
                    p2 = oldPosition;
                }
                if (p2 < 0) {
                    p2 = 0;
                }

                System.out.println("Player 2 Position: " + p2);

                if (p2 == 100) {
                    break;
                }

                if (option != 1) {
                    currentPlayer = 1;
                }
            }
        }

        System.out.println("Winner: Player " + currentPlayer);
    }
}
