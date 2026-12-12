import java.awt.*;

public class SunEffect {

    private final int x;
    private final int row;
    private final int amount;

    private int age;

    private static final int MAX_AGE = 40;

    public SunEffect(int x, int row, int amount) {

        this.x = x;
        this.row = row;
        this.amount = amount;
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
                + row * GamePanel.CELL_SIZE
                + 25 - age;

        float opacity = 1.0f
                - age / (float) MAX_AGE;

        g.setComposite(
                AlphaComposite.getInstance(
                        AlphaComposite.SRC_OVER,
                        opacity
                )
        );

        // Sun glow
        g.setColor(new Color(255, 230, 90, 70));
        g.fillOval(x - 25, y - 25, 50, 50);

        // Sun rays
        g.setColor(new Color(255, 225, 80));
        g.setStroke(new BasicStroke(2));

        for (int i = 0; i < 12; i++) {

            double angle = i * Math.PI / 6;

            int x1 = x + (int) (16 * Math.cos(angle));
            int y1 = y + (int) (16 * Math.sin(angle));

            int x2 = x + (int) (23 * Math.cos(angle));
            int y2 = y + (int) (23 * Math.sin(angle));

            g.drawLine(x1, y1, x2, y2);
        }

        // Sun body
        g.setPaint(new GradientPaint(
                x, y - 15, new Color(255, 250, 165),
                x, y + 15, new Color(255, 180, 30)
        ));

        g.fillOval(x - 15, y - 15, 30, 30);

        // Floating sun amount
        g.setFont(new Font(
                "SansSerif", Font.BOLD, 18
        ));

        g.setColor(new Color(90, 65, 20));
        g.drawString("+" + amount, x + 25, y + 6);

        g.setColor(new Color(255, 250, 170));
        g.drawString("+" + amount, x + 24, y + 5);

        g.dispose();
    }
}