public class NormalZombie extends Zombie {

    public static final int HEALTH = 200;
    public static final double SPEED = 0.5;

    public NormalZombie(int row, double startX) {
        super(HEALTH, row, startX, SPEED);
    }

    @Override
    public String getType() {
        return "Normal Zombie";
    }
}