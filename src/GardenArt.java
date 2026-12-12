import java.awt.*;

public final class GardenArt {

    private GardenArt() {
    }

    public static void drawSunflower(Graphics2D graphics, int x, int y) {

        Graphics2D g = (Graphics2D) graphics.create();

        g.translate(x, y);

        g.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        drawStem(g);

        // Flower petals
        for (int i = 0; i < 12; i++) {

            double angle = i * Math.PI * 2 / 12;

            int px = (int) (25 * Math.cos(angle));
            int py = (int) (25 * Math.sin(angle)) - 12;

            g.setColor(new Color(218, 139, 24));
            g.fillOval(px - 11, py - 11, 22, 22);

            g.setPaint(new GradientPaint(
                    px, py - 10, new Color(255, 239, 110),
                    px, py + 10, new Color(255, 177, 30)
            ));

            g.fillOval(px - 9, py - 10, 18, 19);
        }

        // Flower face
        g.setColor(new Color(151, 89, 30));
        g.fillOval(-23, -35, 46, 46);

        g.setPaint(new GradientPaint(
                0, -32, new Color(255, 211, 105),
                0, 12, new Color(213, 139, 47)
        ));

        g.fillOval(-20, -32, 40, 40);

        // Eyes
        g.setColor(new Color(65, 40, 20));

        g.fillOval(-12, -21, 8, 12);
        g.fillOval(5, -21, 8, 12);

        g.setColor(Color.WHITE);

        g.fillOval(-10, -19, 3, 4);
        g.fillOval(7, -19, 3, 4);

        // Smile
        g.setColor(new Color(91, 49, 23));
        g.setStroke(new BasicStroke(2.5f));

        g.drawArc(-9, -13, 18, 12, 190, 160);

        // Cheeks
        g.setColor(new Color(240, 126, 82, 160));

        g.fillOval(-17, -9, 8, 5);
        g.fillOval(10, -9, 8, 5);

        g.dispose();
    }

    public static void drawPeashooter(Graphics2D graphics, int x, int y) {

        Graphics2D g = (Graphics2D) graphics.create();

        g.translate(x, y);

        g.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        drawStem(g);

        // Head outline
        g.setColor(new Color(29, 103, 39));
        g.fillOval(-30, -39, 59, 53);

        // Head gradient
        g.setPaint(new GradientPaint(
                0, -38, new Color(164, 235, 95),
                0, 15, new Color(47, 154, 53)
        ));

        g.fillOval(-27, -36, 53, 47);

        // Shooting mouth
        g.setColor(new Color(30, 111, 40));
        g.fillRoundRect(10, -25, 32, 31, 15, 15);

        g.setColor(new Color(99, 201, 69));
        g.fillRoundRect(12, -22, 28, 25, 13, 13);

        g.setColor(new Color(23, 78, 31));
        g.fillOval(28, -22, 15, 25);

        g.setColor(new Color(11, 47, 20));
        g.fillOval(32, -17, 8, 15);

        // Eye
        g.setColor(new Color(20, 43, 22));
        g.fillOval(-12, -26, 11, 16);

        g.setColor(Color.WHITE);
        g.fillOval(-10, -24, 4, 5);

        // Highlight
        g.setColor(new Color(255, 255, 255, 90));
        g.fillOval(-22, -30, 14, 7);

        g.dispose();
    }

    private static void drawStem(Graphics2D g) {

        // Shadow
        g.setColor(new Color(20, 55, 15, 85));
        g.fillOval(-33, 29, 66, 14);

        // Stem
        g.setColor(new Color(28, 100, 35));
        g.fillRoundRect(-7, -5, 14, 42, 10, 10);

        g.setColor(new Color(91, 180, 55));
        g.fillRoundRect(-4, -5, 6, 38, 5, 5);

        // Leaves
        g.setPaint(new GradientPaint(
                0, 12, new Color(134, 211, 66),
                0, 35, new Color(35, 125, 38)
        ));

        g.fillOval(-32, 16, 32, 15);
        g.fillOval(0, 20, 32, 15);

        // Leaf veins
        g.setColor(new Color(36, 112, 39));

       g.drawLine(-25, 23, -3, 26);
g.drawLine(3, 28, 25, 26);
    }

public static void drawZombie(Graphics2D graphics,
                              int x, int y,
                              boolean hasCone,
                              int frame) {

    Graphics2D g = (Graphics2D) graphics.create();

    g.translate(x, y);

    g.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
    );

    // Walking animation
    int step = (int) (Math.sin(frame * 0.2) * 9);

    // Shadow
    g.setColor(new Color(25, 50, 20, 80));
    g.fillOval(-30, 34, 60, 12);

    // Legs
    g.setColor(new Color(42, 57, 77));

    g.fillRoundRect(-15 + step, 14, 13, 25, 6, 6);
    g.fillRoundRect(4 - step, 14, 13, 25, 6, 6);

    // Shoes
    g.setColor(new Color(48, 35, 29));

    g.fillRoundRect(-20 + step, 33, 20, 10, 5, 5);
    g.fillRoundRect(-1 - step, 33, 20, 10, 5, 5);

    // Jacket
    g.setPaint(new GradientPaint(
            0, -8, new Color(151, 104, 75),
            0, 28, new Color(80, 49, 39)
    ));

    g.fillRoundRect(-21, -7, 42, 36, 8, 8);

    // Shirt
    g.setColor(new Color(221, 219, 190));
    g.fillRect(-6, -6, 12, 29);

    // Red tie
    g.setColor(new Color(180, 48, 42));

    g.fillPolygon(
            new int[]{-5, 5, 3, 0, -3},
            new int[]{-5, -5, 17, 23, 17},
            5
    );

    // Moving arm
    g.setColor(new Color(112, 142, 91));

    g.fillRoundRect(
            -37, -6 + step / 3,
            31, 12, 7, 7
    );

    // Hand
    g.setColor(new Color(174, 193, 142));

    g.fillOval(-44, -7 + step / 3, 14, 14);

    // Head outline
    g.setColor(new Color(65, 86, 55));
    g.fillRoundRect(-24, -43, 48, 43, 16, 16);

    // Head gradient
    g.setPaint(new GradientPaint(
            0, -42, new Color(188, 211, 156),
            0, 0, new Color(104, 139, 86)
    ));

    g.fillRoundRect(-21, -40, 42, 37, 13, 13);

    // Eyes
    g.setColor(Color.WHITE);

    g.fillOval(-18, -32, 15, 15);
    g.fillOval(0, -30, 13, 13);

    // Pupils
    g.setColor(new Color(33, 43, 28));

    g.fillOval(-15, -27, 5, 6);
    g.fillOval(2, -26, 5, 6);

    // Mouth
    g.setColor(new Color(48, 49, 34));

    g.fillRoundRect(-15, -13, 28, 11, 5, 5);

    // Teeth
    g.setColor(new Color(237, 231, 200));

    g.fillRect(-11, -13, 6, 5);
    g.fillRect(2, -13, 6, 5);

    // Conehead zombie helmet
    if (hasCone) {

        g.setPaint(new GradientPaint(
                -20, -40, new Color(255, 193, 64),
                20, -40, new Color(207, 81, 20)
        ));

        g.fillPolygon(
                new int[]{-23, -5, 23},
                new int[]{-34, -58, -34},
                3
        );

        g.setColor(new Color(182, 73, 18));
        g.fillRoundRect(-25, -37, 50, 7, 4, 4);

        g.setColor(new Color(255, 222, 157));
        g.drawLine(-15, -43, 12, -43);
    }

    g.dispose();
}
public static void drawProjectile(Graphics2D graphics,
                                  int x, int y) {

    Graphics2D g = (Graphics2D) graphics.create();

    // Projectile trail
    for (int i = 5; i >= 1; i--) {

        int size = 14 - i * 2;

        g.setColor(new Color(
                190, 255, 90, 140 - i * 20
        ));

        g.fillOval(
                x - i * 8 - size / 2,
                y - size / 2,
                size,
                size
        );
    }

    // Glow effect
    g.setColor(new Color(200, 255, 100, 65));
    g.fillOval(x - 15, y - 15, 30, 30);

    // Projectile outline
    g.setColor(new Color(34, 112, 29));
    g.fillOval(x - 10, y - 10, 20, 20);

    // Projectile gradient
    g.setPaint(new GradientPaint(
            x, y - 9, new Color(218, 255, 140),
            x, y + 9, new Color(70, 171, 37)
    ));

    g.fillOval(x - 8, y - 8, 16, 16);

    // Light reflection
    g.setColor(new Color(245, 255, 220));
    g.fillOval(x - 5, y - 6, 6, 5);

          g.dispose();
    }
}