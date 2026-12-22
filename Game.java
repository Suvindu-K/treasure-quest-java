import java.util.Scanner;

public class Game {
    private static final int SIZE = 5;
    private static final int TOTAL_TREASURES = 3;

    private final char[][] map = {
        {'.', '.', 'T', '.', '.'},
        {'.', '#', '.', '.', '.'},
        {'.', '.', '.', '#', 'T'},
        {'T', '.', '#', '.', '.'},
        {'.', '.', '.', '.', 'E'}
    };

    private final Player player = new Player(0, 0);
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        System.out.println("================================");
        System.out.println("         TREASURE QUEST         ");
        System.out.println("================================");
        System.out.println("Collect all 3 treasures and reach the exit.");
        System.out.println("Controls: W = up, A = left, S = down, D = right");
        System.out.println("Avoid traps (#). You have 3 lives.");
        System.out.println();

        while (player.getLives() > 0) {
            printMap();
            printStatus();

            System.out.print("Your move (W/A/S/D, Q to quit): ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.equals("Q")) {
                System.out.println("Thanks for playing!");
                return;
            }

            if (!makeMove(input)) {
                System.out.println("Please enter W, A, S, D or Q.");
            }

            if (hasWon()) {
                printMap();
                System.out.println("You found every treasure and reached the exit!");
                System.out.println("YOU WIN! Final score: " + (player.getTreasures() * 100));
                return;
            }
        }

        System.out.println("Game over! You ran out of lives.");
        System.out.println("You collected " + player.getTreasures() + " treasure(s).");
    }

    private boolean makeMove(String input) {
        int dx = 0;
        int dy = 0;

        switch (input) {
            case "W": dy = -1; break;
            case "A": dx = -1; break;
            case "S": dy = 1; break;
            case "D": dx = 1; break;
            default: return false;
        }

        int newX = player.getX() + dx;
        int newY = player.getY() + dy;

        if (!isInsideMap(newX, newY)) {
            System.out.println("You cannot move outside the map!");
            return true;
        }

        if (map[newY][newX] == '#') {
            player.loseLife();
            System.out.println("Oh no! You stepped on a trap and lost one life.");
            return true;
        }

        player.move(dx, dy);

        if (map[newY][newX] == 'T') {
            player.collectTreasure();
            map[newY][newX] = '.';
            System.out.println("Treasure collected! +100 points.");
        }

        return true;
    }

    private boolean isInsideMap(int x, int y) {
        return x >= 0 && x < SIZE && y >= 0 && y < SIZE;
    }

    private boolean hasWon() {
        return player.getTreasures() == TOTAL_TREASURES
                && map[player.getY()][player.getX()] == 'E';
    }

    private void printMap() {
        System.out.println();
        System.out.println("Map: P = you, T = treasure, # = trap, E = exit");
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                if (x == player.getX() && y == player.getY()) {
                    System.out.print("P ");
                } else {
                    System.out.print(map[y][x] + " ");
                }
            }
            System.out.println();
        }
    }

    private void printStatus() {
        System.out.println("Treasures: " + player.getTreasures() + "/" + TOTAL_TREASURES
                + " | Lives: " + player.getLives());
    }
}
