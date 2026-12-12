import java.awt.*;

public class HitEffect {

    private final int x;
    private final int row;
    private final int damage;

    private int age;

    private static final int MAX_AGE = 22;

    public HitEffect(int x, int row, int damage) {
        this.x = x;
        this.row = row;
        this.damage = damage;
        this.age = 0;
    }

    public void update() {
        age++;
    }

    public boolean isFinished() {
        return age >= MAX_AGE;
    }

    public void draw(Graphics2D graphics) {

        if (isFinished()) {
            return;
        }

        Graphics2D g = (Graphics2D) graphics.create();

        int y = GamePanel.TOP_BAR
                + row * GamePanel.CELL_SIZE + 50;

        float opacity = 1.0f - age / (float) MAX_AGE;

        g.setComposite(
                AlphaComposite.getInstance(
                        AlphaComposite.SRC_OVER,
                        opacity
                )
        );

        for (int i = 0; i < 8; i++) {

            double angle = i * Math.PI / 4;

            int distance = age * 2;

            int px = x + (int) (
                    Math.cos(angle) * distance
            );

            int py = y + (int) (
                    Math.sin(angle) * distance
            );

            g.setColor(new Color(220, 255, 130));

            g.fillOval(px - 3, py - 3, 6, 6);
        }

        g.setFont(new Font(
                "SansSerif", Font.BOLD, 18
        ));

        int textY = y - 20 - age * 2;

        g.setColor(new Color(45, 75, 30));

        g.drawString(
                "-" + damage,
                x - 11, textY + 1
        );

        g.setColor(new Color(255, 247, 170));

        g.drawString(
                "-" + damage,
                x - 12, textY
        );

        g.dispose();
    }
}