import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/** Receives input and renders the model using Java 2D; game logic stays in the controller. */
public class GamePanel extends JPanel {
    public static final int TOP_BAR = 100;
    public static final int CELL_SIZE = 100;
    public static final int TICK_MS = 30;
    private final GameController controller;
    private final Timer gameTimer;
    private String selectedPlant = "SUNFLOWER";
    private String statusMessage = "Plant a sunflower, then press Start.";

    public GamePanel(GameController controller) {
        this.controller = controller;
        setPreferredSize(new Dimension(GameController.COLS * CELL_SIZE,
                TOP_BAR + GameController.ROWS * CELL_SIZE));
        gameTimer = new Timer(TICK_MS, e -> {
            controller.updateGame();
            if (!controller.isRunning()) ((Timer) e.getSource()).stop();
            repaint();
        });
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int x = e.getX(), y = e.getY();
                if (y < TOP_BAR) {
                    if (y >= 14 && y <= 86 && x >= 150 && x < 260) selectedPlant = "SUNFLOWER";
                    else if (y >= 14 && y <= 86 && x >= 270 && x < 380) selectedPlant = "PEASHOOTER";
                    statusMessage = "Selected: " + selectedPlant;
                } else {
                    int row = (y - TOP_BAR) / CELL_SIZE;
                    int col = x / CELL_SIZE;
                    try {
                        controller.plantAt(row, col, selectedPlant);
                        statusMessage = "Planted successfully.";
                    } catch (Exception ex) { statusMessage = ex.getMessage(); }
                }
                repaint();
            }
        });
    }

    public void startGame() {
        if (controller.isWin() || controller.isGameOver()) {
            statusMessage = "Press Restart to play again.";
        } else {
            controller.startGame();
            gameTimer.start();
            statusMessage = "Defend all five lanes!";
        }
        repaint();
    }

    public void restartGame() {
        gameTimer.stop();
        controller.resetGame();
        selectedPlant = "SUNFLOWER";
        statusMessage = "Plant a sunflower, then press Start.";
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        drawHeader(g);
        for (int r = 0; r < GameController.ROWS; r++) {
            for (int c = 0; c < GameController.COLS; c++) {
                int x = c * CELL_SIZE, y = TOP_BAR + r * CELL_SIZE;
                g.setColor((r + c) % 2 == 0 ? new Color(129, 180, 81) : new Color(114, 164, 70));
                g.fillRect(x, y, CELL_SIZE, CELL_SIZE);
                g.setColor(new Color(50, 95, 43, 65));
                g.drawRect(x, y, CELL_SIZE, CELL_SIZE);
            }
        }
        for (Plant p : controller.getPlants()) drawPlant(g, p);
        for (Projectile p : controller.getProjectiles()) {
            int x = (int) p.getX(), y = TOP_BAR + p.getRow() * CELL_SIZE + 50;
            g.setColor(new Color(39, 102, 43)); g.fillOval(x - 7, y - 7, 14, 14);
            g.setColor(new Color(190, 239, 111)); g.fillOval(x - 4, y - 5, 7, 7);
        }
        for (Zombie z : controller.getZombies()) drawZombie(g, z);
        if (controller.isGameOver() || controller.isWin()) {
            g.setColor(new Color(15, 28, 21, 210)); g.fillRoundRect(180, 245, 540, 190, 24, 24);
            g.setFont(new Font("SansSerif", Font.BOLD, 48));
            g.setColor(controller.isWin() ? new Color(224, 245, 161) : new Color(255, 164, 136));
            centered(g, controller.isWin() ? "YOU WIN!" : "GAME OVER", 450, 325);
            g.setFont(new Font("SansSerif", Font.PLAIN, 20)); g.setColor(Color.WHITE);
            centered(g, "Press Restart to return to the lawn", 450, 375);
        }
        g.dispose();
    }

    private void drawHeader(Graphics2D g) {
        g.setColor(new Color(27, 50, 36)); g.fillRect(0, 0, getWidth(), TOP_BAR);
        g.setColor(new Color(255, 210, 76)); g.fillOval(18, 19, 24, 24);
        g.setFont(new Font("SansSerif", Font.BOLD, 26));
        g.drawString(Integer.toString(controller.getSunCount()), 51, 40);
        g.setFont(new Font("SansSerif", Font.PLAIN, 13)); g.drawString("SUN", 18, 65);
        drawCard(g, 150, "Sunflower", Sunflower.COST, "SUNFLOWER");
        drawCard(g, 270, "Peashooter", Peashooter.COST, "PEASHOOTER");
        g.setFont(new Font("SansSerif", Font.BOLD, 17)); g.setColor(Color.WHITE);
        g.drawString("Wave: " + controller.getSpawned() + "/" + GameController.TOTAL_ZOMBIES, 406, 32);
        g.drawString("Defeated: " + controller.getDefeated(), 610, 32);
        g.setFont(new Font("SansSerif", Font.PLAIN, 15)); g.setColor(new Color(217, 233, 207));
        g.drawString(statusMessage, 406, 64);
    }

    private void drawCard(Graphics2D g, int x, String name, int cost, String type) {
        g.setColor(type.equals(selectedPlant) ? new Color(242, 210, 99) : new Color(108, 143, 99));
        g.fillRoundRect(x, 14, 110, 72, 12, 12);
        g.setColor(new Color(34, 65, 43)); g.fillRoundRect(x + 3, 17, 104, 66, 10, 10);
        g.setFont(new Font("SansSerif", Font.BOLD, 14)); g.setColor(Color.WHITE);
        centered(g, name, x + 55, 42);
        g.setColor(new Color(255, 217, 92)); centered(g, cost + " sun", x + 55, 65);
    }

    private void drawPlant(Graphics2D g, Plant p) {
        int x = (int) p.getX(), y = TOP_BAR + p.getRow() * CELL_SIZE + 50;
        g.setColor(new Color(48, 111, 43)); g.fillOval(x - 25, y + 27, 50, 12);
        g.setColor(new Color(36, 112, 49)); g.fillRoundRect(x - 6, y - 5, 12, 40, 8, 8);
        g.fillOval(x - 25, y + 12, 24, 13); g.fillOval(x + 1, y + 17, 25, 13);
        if (p instanceof Sunflower) {
            g.setColor(new Color(255, 205, 65));
            for (int i = 0; i < 10; i++) {
                double a = i * 2 * Math.PI / 10;
                g.fillOval(x + (int)(22*Math.cos(a)) - 9, y - 11 + (int)(22*Math.sin(a)) - 9, 18, 18);
            }
            g.setColor(new Color(143, 87, 37)); g.fillOval(x - 18, y - 29, 36, 36);
            g.setColor(new Color(255, 233, 157)); g.fillOval(x - 9, y - 18, 5, 5); g.fillOval(x + 4, y - 18, 5, 5);
            g.drawArc(x - 8, y - 13, 16, 12, 190, 160);
        } else {
            g.setColor(new Color(43, 137, 51)); g.fillOval(x - 25, y - 33, 49, 43);
            g.setColor(new Color(86, 190, 62)); g.fillOval(x - 22, y - 30, 43, 35);
            g.fillRoundRect(x + 9, y - 21, 26, 21, 10, 10);
            g.setColor(new Color(29, 91, 43)); g.fillOval(x + 24, y - 20, 11, 19);
            g.setColor(new Color(25, 54, 27)); g.fillOval(x - 5, y - 23, 6, 9);
        }
        healthBar(g, x - 25, y + 40, 50, p.getHealth(), 100);
    }

    private void drawZombie(Graphics2D g, Zombie z) {
        int x = (int) z.getX(), y = TOP_BAR + z.getRow() * CELL_SIZE + 50;
        g.setColor(new Color(44, 73, 65)); g.fillRoundRect(x - 14, y + 11, 12, 30, 5, 5);
        g.fillRoundRect(x + 4, y + 11, 12, 30, 5, 5);
        g.setColor(new Color(112, 72, 58)); g.fillRoundRect(x - 20, y - 6, 40, 34, 7, 7);
        g.setColor(new Color(157, 183, 151)); g.fillRoundRect(x - 25, y - 12, 28, 11, 6, 6);
        g.fillRoundRect(x - 21, y - 36, 42, 36, 12, 12);
        g.setColor(Color.WHITE); g.fillOval(x - 15, y - 28, 11, 10); g.fillOval(x + 1, y - 28, 11, 10);
        g.setColor(new Color(36, 48, 39)); g.fillOval(x - 13, y - 25, 4, 4); g.fillOval(x + 3, y - 25, 4, 4);
        g.drawLine(x - 10, y - 8, x + 8, y - 8);
        if (z instanceof ConeheadZombie && ((ConeheadZombie) z).hasCone()) {
            g.setColor(new Color(242, 135, 37));
            g.fillPolygon(new int[]{x - 24, x, x + 24}, new int[]{y - 29, y - 49, y - 29}, 3);
        }
        healthBar(g, x - 25, y + 43, 50, z.getHealth(), z instanceof ConeheadZombie ? 570 : 200);
    }

    private void healthBar(Graphics2D g, int x, int y, int w, int health, int max) {
        g.setColor(new Color(34, 63, 37)); g.fillRoundRect(x, y, w, 5, 4, 4);
        g.setColor(new Color(237, 224, 112)); g.fillRoundRect(x, y, (int)(w * Math.min(1.0, health / (double)max)), 5, 4, 4);
    }

    private void centered(Graphics2D g, String text, int x, int y) {
        g.drawString(text, x - g.getFontMetrics().stringWidth(text) / 2, y);
    }
}
