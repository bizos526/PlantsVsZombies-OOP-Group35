/** Common contract for objects that can take damage. */
public interface Damageable {
    void takeDamage(int dmg);
    boolean isDead();
}
