import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Owns the board, resources and simulation. No drawing or mouse handling here.
 */
public class GameController {
    public static final int ROWS = 5;
    public static final int COLS = 9;
    public static final int INITIAL_SUN = 50;
    public static final int FIRST_SPAWN_TICK = 250;
    public static final int SPAWN_INTERVAL = 150;
    public static final int TOTAL_ZOMBIES = 8;
    private static final int[] SPAWN_ROWS = { 2, 0, 4, 1, 3, 2, 0, 4 };
    private List<Plant> plants;
    private List<Zombie> zombies;
    private List<Projectile> projectiles;
    private List<HitEffect> hitEffects;
    private List<SunEffect> sunEffects;
    private Plant[][] grid;
    private int sunCount;
    private int elapsedTicks;
    private int spawned;
    private int defeated;
    private boolean isGameOver;
    private boolean isWin;
    private boolean running;

    public GameController() {
        resetGame();
    }

    public void resetGame() {
        plants = new ArrayList<>();
        zombies = new ArrayList<>();
        projectiles = new ArrayList<>();
        hitEffects = new ArrayList<>();
        sunEffects = new ArrayList<>();
        grid = new Plant[ROWS][COLS];
        sunCount = INITIAL_SUN;
        elapsedTicks = spawned = defeated = 0;
        isGameOver = isWin = running = false;
    }

    public void startGame() {
        if (!isGameOver && !isWin)
            running = true;
    }

    public void plantAt(int row, int col, String plantType) throws Exception {
        if (isGameOver || isWin)
            throw new Exception("Restart to play again.");
        if (row < 0 || row >= ROWS || col < 0 || col >= COLS)
            throw new Exception("Position is outside the lawn.");
        if (grid[row][col] != null)
            throw new Exception("This cell already has a plant.");
        Plant newPlant;
        if ("SUNFLOWER".equals(plantType))
            newPlant = new Sunflower(row, col);
        else if ("PEASHOOTER".equals(plantType))
            newPlant = new Peashooter(row, col);
        else
            throw new Exception("Select a valid plant.");
        if (sunCount < newPlant.getCost())
            throw new Exception("Not enough sun.");
        // Change the state only after every validation succeeds.
        plants.add(newPlant);
        grid[row][col] = newPlant;
        sunCount -= newPlant.getCost();
    }

    public void updateGame() {
        if (!running || isGameOver || isWin)
            return;
        elapsedTicks++;
        for (HitEffect effect : hitEffects) {
            effect.update();
        }

        hitEffects.removeIf(HitEffect::isFinished);
        for (SunEffect effect : sunEffects) {
            effect.update();
        }

        sunEffects.removeIf(SunEffect::isFinished);
        spawnZombieIfDue();

        // 1. Update all plants; dispatch update() to the actual subclass.
        for (Plant p : plants) {
            if (p.isDead())
                continue;
            p.update();
            if (p instanceof Sunflower) {

                Sunflower sunflower = (Sunflower) p;

                int amount = sunflower.produceSun();

                sunCount += amount;

                if (amount > 0) {

                    SunEffect effect = new SunEffect(
                            (int) p.getX(),
                            p.getRow(),
                            amount);

                    sunEffects.add(effect);
                }
            } else if (p instanceof Peashooter) {
                Projectile bullet = ((Peashooter) p).shoot();
                if (bullet != null)
                    projectiles.add(bullet);
            }
        }
        // 2. Move projectiles and resolve collisions.
        for (Projectile bullet : projectiles) {

            bullet.move();

            boolean hit = bullet.checkHit(zombies);

            if (hit) {

                HitEffect effect = new HitEffect(
                        (int) bullet.getX(),
                        bullet.getRow(),
                        bullet.getDamage());

                hitEffects.add(effect);
            }
        }
        projectiles.removeIf(bullet -> !bullet.isActive());

        // 3. Move zombies or let them bite a nearby plant.
        for (Zombie z : zombies) {
            if (z.isDead())
                continue;
            Plant target = findBlockingPlant(z);
            if (target == null)
                z.move();
            else
                z.attack(target);
            if (z.hasReachedHouse())
                isGameOver = true;
        }

        // 4. Remove dead objects. Keep grid and list consistent.
        for (Plant p : plants) {
            if (p.isDead())
                grid[p.getRow()][p.getCol()] = null;
        }
        plants.removeIf(Plant::isDead);
        int before = zombies.size();
        zombies.removeIf(Zombie::isDead);
        defeated += before - zombies.size();
        if (!isGameOver && spawned == TOTAL_ZOMBIES && zombies.isEmpty())
            isWin = true;
        if (isGameOver || isWin)
            running = false;
    }

    private void spawnZombieIfDue() {
        if (spawned >= TOTAL_ZOMBIES || elapsedTicks < FIRST_SPAWN_TICK + spawned * SPAWN_INTERVAL)
            return;
        int row = SPAWN_ROWS[spawned];
        double startX = COLS * GamePanel.CELL_SIZE - 30;
        Zombie z = (spawned == 5 || spawned == 7)
                ? new ConeheadZombie(row, startX)
                : new NormalZombie(row, startX);
        zombies.add(z);
        spawned++;
    }

    private Plant findBlockingPlant(Zombie z) {
        Plant nearest = null;
        for (Plant p : plants) {
            double gap = z.getX() - p.getX();
            if (!p.isDead() && p.getRow() == z.getRow() && gap >= -10 && gap <= 45
                    && (nearest == null || p.getX() > nearest.getX()))
                nearest = p;
        }
        return nearest;
    }

    public Plant getPlant(int row, int col) {
        if (row < 0 || row >= ROWS || col < 0 || col >= COLS)
            return null;
        return grid[row][col];
    }

    public List<Plant> getPlants() {
        return Collections.unmodifiableList(plants);
    }

    public List<Zombie> getZombies() {
        return Collections.unmodifiableList(zombies);
    }

    public List<Projectile> getProjectiles() {
        return Collections.unmodifiableList(projectiles);
    }

    public int getSunCount() {
        return sunCount;
    }

    public int getSpawned() {
        return spawned;
    }

    public int getDefeated() {
        return defeated;
    }

    public int getElapsedTicks() {
        return elapsedTicks;
    }

    public boolean isRunning() {
        return running;
    }

    public boolean isGameOver() {
        return isGameOver;
    }

    public boolean isWin() {
        return isWin;
    }

    public List<HitEffect> getHitEffects() {
        return Collections.unmodifiableList(hitEffects);
    }

    public List<SunEffect> getSunEffects() {
        return Collections.unmodifiableList(sunEffects);
    }
}
