public class Player {
    private int x;
    private int y;
    private int lives;
    private int treasures;

    public Player(int startX, int startY) {
        x = startX;
        y = startY;
        lives = 3;
        treasures = 0;
    }

    public void move(int dx, int dy) {
        x += dx;
        y += dy;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getLives() {
        return lives;
    }

    public int getTreasures() {
        return treasures;
    }

    public void collectTreasure() {
        treasures++;
    }

    public void loseLife() {
        lives--;
    }
}
