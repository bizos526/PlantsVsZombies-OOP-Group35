/** Creates projectiles at a fixed number of game ticks. */
public class Peashooter extends Plant {
    public static final int COST = 100;
    public static final int HEALTH = 100;
    public static final int SHOOT_INTERVAL = 50;
    private int ticks;

    public Peashooter(int row, int col) {
        super(row, col, HEALTH, COST);
    }

    @Override
    public void update() {
        if (!isDead() && ticks < SHOOT_INTERVAL) ticks++;
    }

    public Projectile shoot() {
        if (!isDead() && ticks >= SHOOT_INTERVAL) {
            ticks = 0;
            return new Projectile(getRow(), getX() + 22,
                    GameController.COLS * GamePanel.CELL_SIZE);
        }
        return null;
    }
}
