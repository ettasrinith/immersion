import java.util.Random;

public class SnakeAndLadder {
    public static void main(String[] args) {
        Random random = new Random();
        int position = 0;
        int count = 0;

        while (position != 100) {
            int dice = random.nextInt(6) + 1;
            int option = random.nextInt(3);
            int oldPosition = position;
            count++;

            if (option == 0) {
                System.out.println("No Play");
            } else if (option == 1) {
                position += dice;
                System.out.println("Ladder");
            } else {
                position -= dice;
                System.out.println("Snake");
            }

            if (position > 100) {
                position = oldPosition;
            }

            if (position < 0) {
                position = 0;
            }

            System.out.println("Dice: " + dice);
            System.out.println("Position: " + position);
        }

        System.out.println("Game Won!");
        System.out.println("Total Dice Rolls: " + count);
    }
}
