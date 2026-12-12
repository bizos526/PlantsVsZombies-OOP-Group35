/** Abstract parent class for every zombie. */
public abstract class Zombie implements Damageable {
    public static final int ROWS = 5;
    public static final int BITE_DAMAGE = 20;
    public static final int BITE_INTERVAL = 30;
    private int health;
    private final int row;
    private double x;
    private final double speed;
    private int biteTicks;

    protected Zombie(int health, int row, double startX, double speed) {
        if (row < 0 || row >= ROWS) throw new IllegalArgumentException("Invalid row");
        if (health <= 0 || speed <= 0) throw new IllegalArgumentException("Invalid stats");
        this.health = health;
        this.row = row;
        this.x = startX;
        this.speed = speed;
    }

    public void move() {
        if (!isDead()) {
            x -= speed;
            biteTicks = 0;
        }
    }

    /** A stationary zombie bites a nearby plant once per bite interval. */
    public void attack(Damageable target) {
        if (isDead() || target.isDead()) return;
        if (++biteTicks >= BITE_INTERVAL) {
            target.takeDamage(BITE_DAMAGE);
            biteTicks = 0;
        }
    }

    @Override
    public void takeDamage(int dmg) {
        if (dmg > 0) health = Math.max(0, health - dmg);
    }

    @Override
    public boolean isDead() { return health <= 0; }
    public boolean hasReachedHouse() { return x <= 0; }
    public abstract String getType();
    public int getRow() { return row; }
    public double getX() { return x; }
    public int getHealth() { return health; }
    public double getSpeed() { return speed; }
}
