import java.util.List;

/** Pea traveling from left to right in one lane. */
public class Projectile {
    public static final int DEFAULT_DAMAGE = 20;
    public static final double DEFAULT_SPEED = 4.0;
    public static final double HIT_RANGE = 20;
    private final int row;
    private double x;
    private final double speed;
    private final int damage;
    private final double maxX;
    private boolean active = true;

    public Projectile(int row, double startX, double maxX) {
        this(row, startX, maxX, DEFAULT_SPEED, DEFAULT_DAMAGE);
    }

    public Projectile(int row, double startX, double maxX, double speed, int damage) {
        if (row < 0 || row >= Zombie.ROWS) throw new IllegalArgumentException("Invalid row");
        if (speed <= 0 || damage <= 0) throw new IllegalArgumentException("Invalid stats");
        this.row = row;
        this.x = startX;
        this.maxX = maxX;
        this.speed = speed;
        this.damage = damage;
    }

    public void move() {
        if (!active) return;
        x += speed;
        if (x > maxX) active = false;
    }

    public boolean collidesWith(Zombie zombie) {
        return active && !zombie.isDead() && zombie.getRow() == row
                && Math.abs(zombie.getX() - x) <= HIT_RANGE;
    }

    public void hit(Damageable target) {
        if (!active) return;
        target.takeDamage(damage);
        active = false;
    }

    public boolean checkHit(List<Zombie> zombies) {
        // Hit the nearest matching zombie if several overlap.
        Zombie nearest = null;
        for (Zombie z : zombies) {
            if (collidesWith(z) && (nearest == null || z.getX() < nearest.getX())) nearest = z;
        }
        if (nearest == null) return false;
        hit(nearest);
        return true;
    }

    public int getRow() { return row; }
    public double getX() { return x; }
    public int getDamage() { return damage; }
    public boolean isActive() { return active; }
}
