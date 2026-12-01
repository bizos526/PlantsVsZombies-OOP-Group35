/**
 * Lớp cha trừu tượng cho mọi loại zombie.
 * - Encapsulation: các field đều private, chỉ đọc qua getter.
 * - Abstraction: không tạo được "Zombie" chung chung, phải là loại cụ thể.
 */
public abstract class Zombie implements Damageable {

    public static final int ROWS = 5;

    private int health;
    private final int row;      // hàng 0..4
    private double x;           // vị trí ngang (pixel), giảm dần khi đi sang trái
    private final double speed; // số pixel đi được mỗi lần update

    protected Zombie(int health, int row, double startX, double speed) {
        if (row < 0 || row >= ROWS) {
            throw new IllegalArgumentException("Row phải nằm trong 0.." + (ROWS - 1));
        }
        if (health <= 0 || speed <= 0) {
            throw new IllegalArgumentException("Health và speed phải > 0");
        }
        this.health = health;
        this.row = row;
        this.x = startX;
        this.speed = speed;
    }

    /** Di chuyển từ phải sang trái. */
    public void move() {
        if (!isDead()) {
            x -= speed;
        }
    }

    @Override
    public void takeDamage(int dmg) {
        if (dmg <= 0) return;
        health = Math.max(0, health - dmg);
    }

    @Override
    public boolean isDead() {
        return health <= 0;
    }

    /** Zombie đã đi tới nhà (mép trái) → người chơi thua. */
    public boolean hasReachedHouse() {
        return x <= 0;
    }

    /** Mỗi loại zombie tự trả về tên của mình (dùng cho vẽ/log). */
    public abstract String getType();

    public int getRow()       { return row; }
    public double getX()      { return x; }
    public int getHealth()    { return health; }
    public double getSpeed()  { return speed; }
}