/** Produces sun at a fixed number of game ticks. */
public class Sunflower extends Plant {
    public static final int COST = 50;
    public static final int HEALTH = 100;
    public static final int SUN_AMOUNT = 25;
    public static final int PRODUCTION_INTERVAL = 100;
    private int ticks;

    public Sunflower(int row, int col) {
        super(row, col, HEALTH, COST);
    }

    @Override
    public void update() {
        if (!isDead() && ticks < PRODUCTION_INTERVAL) ticks++;
    }

    public int produceSun() {
        if (!isDead() && ticks >= PRODUCTION_INTERVAL) {
            ticks = 0;
            return SUN_AMOUNT;
        }
        return 0;
    }
}
