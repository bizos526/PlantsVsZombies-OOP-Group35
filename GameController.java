import java.util.ArrayList;
import java.util.List;

public class GameController {
    public static final int ROWS = 5;
    public static final int COLS = 9;

    private List<Plant> plants;
    private List<Zombie> zombies;
    private List<Projectile> projectiles;
    private Plant[][] grid;

    private int sunCount;
    private boolean isGameOver;
    private boolean isWin;

    public GameController() {
        resetGame();
    }

    public void resetGame() {
        plants = new ArrayList<>();
        zombies = new ArrayList<>();
        projectiles = new ArrayList<>();
        grid = new Plant[ROWS][COLS];
        sunCount = 50; // Sun khởi đầu
        isGameOver = false;
        isWin = false;
    }

    // Xử lý trồng cây và ném Exception nếu thao tác sai
    public void plantAt(int row, int col, String plantType) throws Exception {
        if (row < 0 || row >= ROWS || col < 0 || col >= COLS) {
            throw new Exception("Vi tri ngoai ban do!");
        }
        if (grid[row][col] != null) {
            throw new Exception("O nay da co cay!");
        }

        Plant newPlant = null;
        if ("SUNFLOWER".equals(plantType)) {
            if (sunCount < 50) throw new Exception("Khong du Sun cho Sunflower!");
            sunCount -= 50;
            newPlant = new Sunflower(row, col);
        } else if ("PEASHOOTER".equals(plantType)) {
            if (sunCount < 100) throw new Exception("Khong du Sun cho Peashooter!");
            sunCount -= 100;
            newPlant = new Peashooter(row, col);
        }

        if (newPlant != null) {
            plants.add(newPlant);
            grid[row][col] = newPlant;
        }
    }

    public void updateGame() {
        if (isGameOver || isWin) return;

        // 1. Update Plants (Polymorphism)
        for (Plant p : plants) {
            p.update();
            if (p instanceof Sunflower) {
                sunCount += ((Sunflower) p).produceSun();
            } else if (p instanceof Peashooter) {
                Projectile bullet = ((Peashooter) p).shoot();
                if (bullet != null) projectiles.add(bullet);
            }
        }

        // 2. Update Projectiles & Check Collision với Zombie
        // (Người 3 gọi hàm di chuyển đạn và kiểm tra tọa độ x cùng hàng với Zombie)

        // 3. Update Zombies & Check Win/Lose
        for (Zombie z : zombies) {
            z.move();
            if (z.getX() <= 0) {
                isGameOver = true;
            }
        }

        // 4. Xóa đối tượng đã chết (Collections)
        plants.removeIf(p -> p.getHealth() <= 0);
        zombies.removeIf(z -> z.getHealth() <= 0);
    }

    // Các Getter để GamePanel lấy dữ liệu vẽ lên màn hình
    public List<Plant> getPlants() { return plants; }
    public List<Zombie> getZombies() { return zombies; }
    public List<Projectile> getProjectiles() { return projectiles; }
    public int getSunCount() { return sunCount; }
    public boolean isGameOver() { return isGameOver; }
    public boolean isWin() { return isWin; }
}
