import java.util.List;

/**
 * Viên đạn đậu do Peashooter bắn ra, bay từ trái sang phải trên một hàng.
 * - Encapsulation: field private, chỉ đọc qua getter.
 * - Interface/Polymorphism: gây sát thương qua Damageable, không cần biết
 *   đó là NormalZombie hay ConeheadZombie.
 */
public class Projectile {

    public static final int DEFAULT_DAMAGE = 20;
    public static final double DEFAULT_SPEED = 4.0;
    public static final double HIT_RANGE = 20; // khoảng cách (pixel) coi là trúng

    private final int row;
    private double x;
    private final double speed;
    private final int damage;
    private final double maxX;   // mép phải màn hình
    private boolean active = true;

    public Projectile(int row, double startX, double maxX) {
        this(row, startX, maxX, DEFAULT_SPEED, DEFAULT_DAMAGE);
    }

    public Projectile(int row, double startX, double maxX, double speed, int damage) {
        if (row < 0 || row >= Zombie.ROWS) {
            throw new IllegalArgumentException("Row phải nằm trong 0.." + (Zombie.ROWS - 1));
        }
        if (speed <= 0 || damage <= 0) {
            throw new IllegalArgumentException("Speed and damage must be > 0");
        }
        this.row = row;
        this.x = startX;
        this.maxX = maxX;
        this.speed = speed;
        this.damage = damage;
    }

    /** Bay sang phải; ra khỏi màn hình thì ngừng hoạt động. */
    public void move() {
        if (!active) return;
        x += speed;
        if (x > maxX) {
            active = false;
        }
    }

    /** Đạn có chạm zombie này không (cùng hàng, zombie còn sống, đủ gần). */
    public boolean collidesWith(Zombie zombie) {
        return active
                && !zombie.isDead()
                && zombie.getRow() == row
                && Math.abs(zombie.getX() - x) <= HIT_RANGE;
    }

    /** Gây sát thương cho đối tượng rồi biến mất (mỗi viên chỉ trúng 1 lần). */
    public void hit(Damageable target) {
        if (!active) return;
        target.takeDamage(damage);
        active = false;
    }

    /**
     * Tìm zombie đầu tiên bị trúng trong danh sách và gây sát thương.
     * @return true nếu trúng.
     */
    public boolean checkHit(List<Zombie> zombies) {
        for (Zombie z : zombies) {
            if (collidesWith(z)) {
                hit(z);
                return true;
            }
        }
        return false;
    }

    public int getRow()       { return row; }
    public double getX()      { return x; }
    public int getDamage()    { return damage; }
    public boolean isActive() { return active; }
}