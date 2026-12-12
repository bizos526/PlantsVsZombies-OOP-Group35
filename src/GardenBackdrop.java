import java.awt.*;
import java.util.Random;

public final class GardenBackdrop {

    private GardenBackdrop() {
    }

    public static void draw(Graphics2D graphics) {

        Graphics2D g = (Graphics2D) graphics.create();

        int cell = GamePanel.CELL_SIZE;
        int top = GamePanel.TOP_BAR;

        Random random = new Random(35);

        for (int row = 0; row < GameController.ROWS; row++) {

            for (int col = 0; col < GameController.COLS; col++) {

                int x = col * cell;
                int y = top + row * cell;

                drawGrassCell(g, x, y, cell, row, col);

                // Small grass details
                for (int i = 0; i < 15; i++) {

                    int gx = x + 8 + random.nextInt(cell - 16);

                    int gy = y + 10 + random.nextInt(cell - 20);

                    drawGrass(g, gx, gy);
                }

                // Decorative flowers
                if ((row + col) % 4 == 0) {

                    drawFlower(g, x + 15, y + 18);
                }

                // Decorative stones
                if ((row * 3 + col) % 7 == 0) {

                    drawStone(g, x + 82, y + 84);
                }
            }
        }

        drawBorder(g);

        g.dispose();
    }

    private static void drawGrassCell(
            Graphics2D g, int x, int y,
            int cell, int row, int col) {

        boolean light = (row + col) % 2 == 0;

        Color upper;
        Color lower;

        if (light) {

            upper = new Color(159, 211, 89);
            lower = new Color(106, 167, 52);

        } else {

            upper = new Color(133, 190, 69);
            lower = new Color(84, 148, 44);
        }

        g.setPaint(new GradientPaint(
                x, y, upper,
                x, y + cell, lower
        ));

        g.fillRect(x, y, cell, cell);

        g.setColor(new Color(255, 255, 255, 40));

        g.drawLine(x, y, x + cell, y);

        g.setColor(new Color(35, 90, 30, 55));

        g.drawRect(x, y, cell, cell);
    }

    private static void drawGrass(
            Graphics2D g, int x, int y) {

        g.setColor(new Color(40, 110, 25, 65));

        g.drawLine(x, y, x - 3, y - 5);

        g.drawLine(x, y, x + 2, y - 7);

        g.setColor(new Color(200, 235, 120, 70));

        g.drawLine(x + 1, y, x + 4, y - 4);
    }

    private static void drawFlower(
            Graphics2D g, int x, int y) {

        g.setColor(new Color(65, 135, 40));

        g.drawLine(x, y, x, y + 8);

        g.setColor(new Color(255, 245, 195));

        g.fillOval(x - 5, y - 2, 5, 5);
        g.fillOval(x + 1, y - 2, 5, 5);
        g.fillOval(x - 2, y - 5, 5, 5);
        g.fillOval(x - 2, y + 1, 5, 5);

        g.setColor(new Color(255, 193, 45));

        g.fillOval(x - 2, y - 2, 5, 5);
    }

    private static void drawStone(
            Graphics2D g, int x, int y) {

        g.setColor(new Color(40, 75, 30, 45));

        g.fillOval(x - 6, y + 3, 15, 5);

        g.setColor(new Color(133, 151, 111));

        g.fillOval(x - 6, y - 3, 13, 9);

        g.setColor(new Color(188, 202, 156));

        g.fillOval(x - 4, y - 2, 7, 4);
    }

    private static void drawBorder(Graphics2D g) {

        int top = GamePanel.TOP_BAR;

        int width =
                GameController.COLS * GamePanel.CELL_SIZE;

        int height =
                GameController.ROWS * GamePanel.CELL_SIZE;

        // Wooden border
        g.setColor(new Color(100, 76, 38));

        g.setStroke(new BasicStroke(7));

        g.drawRect(
                3, top + 3,
                width - 7, height - 7
        );

        // Border highlight
        g.setColor(new Color(192, 155, 80));

        g.setStroke(new BasicStroke(2));

        g.drawRect(
                5, top + 5,
                width - 11, height - 11
        );

        g.setStroke(new BasicStroke(1));
    }
}