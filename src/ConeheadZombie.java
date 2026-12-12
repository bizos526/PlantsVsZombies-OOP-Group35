/**
 * Zombie đội nón: nón hứng sát thương trước, nón vỡ thì mới mất máu thân.
 * Overriding: định nghĩa lại takeDamage() và getHealth().
 */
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
        if (coneHealth > 0) {
            int absorbed = Math.min(coneHealth, dmg);
            coneHealth -= absorbed;
            dmg -= absorbed;
        }
        super.takeDamage(dmg); // phần sát thương còn dư đánh vào thân
    }

    /** Tổng máu = máu nón + máu thân. */
    @Override
    public int getHealth() {
        return coneHealth + super.getHealth();
    }

    public boolean hasCone() {
        return coneHealth > 0;
    }

    @Override
    public String getType() {
        return hasCone() ? "Conehead Zombie" : "Normal Zombie ";
    }
}