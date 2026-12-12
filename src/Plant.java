/** Shared state and behavior of all plants. */
public abstract class Plant implements Damageable {
    private final int row;
    private final int col;
    private int health;
    private final int cost;

    protected Plant(int row, int col, int health, int cost) {
        if (row < 0 || row >= GameController.ROWS || col < 0 || col >= GameController.COLS)
            throw new IllegalArgumentException("Invalid plant position");
        if (health <= 0 || cost < 0) throw new IllegalArgumentException("Invalid plant stats");
        this.row = row;
        this.col = col;
        this.health = health;
        this.cost = cost;
    }

    public abstract void update();

    @Override
    public void takeDamage(int dmg) {
        if (dmg > 0) health = Math.max(0, health - dmg);
    }

    @Override
    public boolean isDead() { return health <= 0; }
    public int getRow() { return row; }
    public int getCol() { return col; }
    public int getHealth() { return health; }
    public int getCost() { return cost; }
    public double getX() { return col * GamePanel.CELL_SIZE + GamePanel.CELL_SIZE / 2.0; }
}
