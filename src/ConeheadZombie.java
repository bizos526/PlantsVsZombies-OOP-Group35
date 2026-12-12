/** Armor absorbs damage before the zombie's body. */
public class ConeheadZombie extends Zombie {
    public static final int BODY_HEALTH = 200;
    public static final int CONE_HEALTH = 370;
    public static final double SPEED = 0.5;
    private int coneHealth = CONE_HEALTH;

    public ConeheadZombie(int row, double startX) {
        super(BODY_HEALTH, row, startX, SPEED);
    }

    @Override
    public void takeDamage(int dmg) {
        if (dmg <= 0) return;
        int absorbed = Math.min(coneHealth, dmg);
        coneHealth -= absorbed;
        super.takeDamage(dmg - absorbed);
    }

    @Override
    public int getHealth() { return coneHealth + super.getHealth(); }
    public boolean hasCone() { return coneHealth > 0; }
    @Override
    public String getType() { return hasCone() ? "Conehead Zombie" : "Normal Zombie"; }
}
