import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;
import java.util.List;

/** Run with java -cp out GameSmokeTest. No external test library required. */
public class GameSmokeTest {
    private static int passed;
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
        passed++;
        System.out.println("PASS: " + message);
    }
    private static void reject(GameController c, int r, int col, String type) {
        int sun = c.getSunCount(), count = c.getPlants().size();
        try { c.plantAt(r, col, type); throw new AssertionError("Should reject placement"); }
        catch (Exception expected) { check(c.getSunCount() == sun && c.getPlants().size() == count, "Invalid placement leaves resources and list unchanged"); }
    }
    private static void advance(GameController c, int ticks) {
        for (int i = 0; i < ticks; i++) c.updateGame();
    }
    public static void main(String[] args) throws Exception {
        GameController c = new GameController();
        check(c.getSunCount() == 50 && c.getPlants().isEmpty(), "Initial state");
        advance(c, 300);
        check(c.getSpawned() == 0, "Game is idle before Start");
        reject(c, 5, 9, "SUNFLOWER");
        reject(c, 0, 0, "INVALID");
        reject(c, 0, 0, "PEASHOOTER");
        c.plantAt(2, 0, "SUNFLOWER");
        check(c.getSunCount() == 0 && c.getPlant(2,0) instanceof Sunflower, "Sunflower placement and deduction");
        reject(c, 2, 0, "SUNFLOWER");
        c.startGame();
        advance(c, 99);
        check(c.getSunCount() == 0, "Sunflower waits 100 ticks");
        advance(c, 1);
        check(c.getSunCount() == 25, "Sunflower produces 25 sun");
        advance(c, 300);
        check(c.getSunCount() == 100 && c.getSpawned() == 2, "Sun accrual and scheduled spawning");
        c.plantAt(2, 1, "PEASHOOTER");
        check(c.getSunCount() == 0 && c.getPlants().size() == 2, "Peashooter placement and deduction");
        advance(c, 49);
        check(c.getProjectiles().isEmpty(), "Peashooter cooldown");
        advance(c, 1);
        check(c.getProjectiles().size() == 1 && c.getProjectiles().get(0).getRow() == 2, "Peashooter shoots in correct lane");
        Plant p = c.getPlant(2,1);
        p.takeDamage(1000);
        advance(c, 1);
        check(p.isDead() && p.getHealth() == 0 && c.getPlant(2,1) == null && !c.getPlants().contains(p), "Dead plants removed from grid and list");
        c.resetGame();
        check(c.getSunCount() == 50 && c.getZombies().isEmpty() && c.getProjectiles().isEmpty() && !c.isRunning(), "Restart clears simulation");
        Zombie z = new NormalZombie(1, 400);
        z.move();
        check(z.getX() == 399.5, "Zombie moves left");
        Plant target = new Sunflower(1, 3);
        for (int i=0; i<30; i++) z.attack(target);
        check(target.getHealth() == 80, "Zombie bite damages plant through interface");
        Projectile bullet = new Projectile(1, 390, 900);
        Zombie otherLane = new NormalZombie(0,390);
        check(!bullet.collidesWith(otherLane), "Projectile ignores different lanes");
        check(bullet.checkHit(List.of(otherLane,z)) && z.getHealth() == 180 && !bullet.isActive(), "Projectile hits once in same lane");
        bullet.hit(z);
        check(z.getHealth() == 180, "Inactive projectile cannot hit twice");
        ConeheadZombie cone = new ConeheadZombie(0, 500);
        cone.takeDamage(400);
        check(!cone.hasCone() && cone.getHealth() == 170, "Cone armor absorbs damage before body");
        cone.takeDamage(999);
        check(cone.isDead() && cone.getHealth() == 0, "Conehead death");
        Projectile edge = new Projectile(0,899,900);
        edge.move();
        check(!edge.isActive(), "Projectile deactivates off-screen");
        c.startGame();
        advance(c, 3000);
        check(c.isGameOver() && !c.isWin() && !c.isRunning(), "Undefended lawn leads to defeat");
        int last = c.getElapsedTicks(); advance(c,10);
        check(c.getElapsedTicks() == last, "Simulation stops after defeat");
        // A legal deterministic player strategy (no injection of resources or enemies).
        GameController win = new GameController();
        win.plantAt(0,0,"SUNFLOWER"); win.startGame();
        int[] order = {2,0,4,1,3};
        for (int t = 0; t < 7000 && win.isRunning(); t++) {
            if (win.getSunCount() >= 50 && t < 650) {
                for (int r = 0; r < 5; r++) if (win.getPlant(r,0)==null) {win.plantAt(r,0,"SUNFLOWER"); break;}
            }
            if (win.getSunCount() >= 100) {
                outer: for (int col=1; col<=3; col++) for (int row:order)
                    if (win.getPlant(row,col)==null) {win.plantAt(row,col,"PEASHOOTER"); break outer;}
            }
            win.updateGame();
        }
        check(win.isWin() && win.getDefeated() == GameController.TOTAL_ZOMBIES && !win.isRunning(), "Legal strategy wins all eight zombies");
        SwingUtilities.invokeAndWait(() -> {
            GameController ui = new GameController(); GamePanel panel = new GamePanel(ui);
            panel.setSize(panel.getPreferredSize());
            panel.dispatchEvent(new MouseEvent(panel, MouseEvent.MOUSE_PRESSED, 0, 0, 200, 40, 1, false));
            panel.dispatchEvent(new MouseEvent(panel, MouseEvent.MOUSE_PRESSED, 0, 0, 50, 350, 1, false));
            check(ui.getPlant(2,0) instanceof Sunflower, "Swing mouse event converts coordinates to correct cell");
            panel.startGame(); check(ui.isRunning(), "Start invokes controller");
            panel.restartGame(); check(!ui.isRunning() && ui.getPlants().isEmpty(), "Restart button handler resets state");
        });
        System.out.println("All " + passed + " checks passed.");
    }
}
