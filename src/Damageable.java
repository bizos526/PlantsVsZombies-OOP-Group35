/** Đối tượng có thể nhận sát thương (Zombie, sau này có thể là Plant). */
public interface Damageable {
    void takeDamage(int dmg);
    boolean isDead();
}