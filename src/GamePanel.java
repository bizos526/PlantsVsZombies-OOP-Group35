import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Receives input and renders the model using Java 2D; game logic stays in the
 * controller.
 */
public class GamePanel extends JPanel {
    public static final int TOP_BAR = 100;
    public static final int CELL_SIZE = 100;
    public static final int TICK_MS = 30;
    private final GameController controller;
    private final Timer gameTimer;
    private int animationFrame = 0;
    private boolean paused = false;
    private int hoverRow = -1;
    private int hoverCol = -1;
    private String selectedPlant = "SUNFLOWER";
    private String statusMessage = "Plant a sunflower, then press Start.";

    public GamePanel(GameController controller) {
        this.controller = controller;
        setPreferredSize(new Dimension(GameController.COLS * CELL_SIZE,
                TOP_BAR + GameController.ROWS * CELL_SIZE));
        gameTimer = new Timer(TICK_MS, e -> {

            animationFrame++;

            controller.updateGame();

            if (!controller.isRunning()) {
                ((Timer) e.getSource()).stop();
            }

            repaint();
        });
        addMouseMotionListener(new MouseAdapter() {

            @Override
            public void mouseMoved(MouseEvent e) {

                int x = e.getX();
                int y = e.getY();

                if (x >= 0
                        && x < GameController.COLS * CELL_SIZE
                        && y >= TOP_BAR
                        && y < TOP_BAR
                                + GameController.ROWS * CELL_SIZE) {

                    hoverRow = (y - TOP_BAR) / CELL_SIZE;
                    hoverCol = x / CELL_SIZE;

                } else {

                    hoverRow = -1;
                    hoverCol = -1;
                }

                repaint();
            }
        });

        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseExited(MouseEvent e) {

                hoverRow = -1;
                hoverCol = -1;

                repaint();
            }
        });
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (paused) {
                    return;
                }
                int x = e.getX(), y = e.getY();
                if (y < TOP_BAR) {
                    if (y >= 14 && y <= 86 && x >= 150 && x < 260)
                        selectedPlant = "SUNFLOWER";
                    else if (y >= 14 && y <= 86 && x >= 270 && x < 380)
                        selectedPlant = "PEASHOOTER";
                    statusMessage = "Selected: " + selectedPlant;
                } else {
                    int row = (y - TOP_BAR) / CELL_SIZE;
                    int col = x / CELL_SIZE;
                    try {
                        controller.plantAt(row, col, selectedPlant);
                        statusMessage = "Planted successfully.";
                    } catch (Exception ex) {
                        statusMessage = ex.getMessage();
                    }
                }
                repaint();
            }
        });

        setupKeyboard();
    }

    private void setupKeyboard() {

        InputMap inputMap = getInputMap(
                JComponent.WHEN_IN_FOCUSED_WINDOW);

        ActionMap actionMap = getActionMap();

        // Key 1: Select Sunflower
        inputMap.put(
                KeyStroke.getKeyStroke("1"),
                "sunflower");

        actionMap.put("sunflower", new AbstractAction() {

            @Override
            public void actionPerformed(
                    java.awt.event.ActionEvent e) {

                if (!paused) {
                    selectedPlant = "SUNFLOWER";
                    statusMessage = "Selected: SUNFLOWER";
                    repaint();
                }
            }
        });

        // Key 2: Select Peashooter
        inputMap.put(
                KeyStroke.getKeyStroke("2"),
                "peashooter");

        actionMap.put("peashooter", new AbstractAction() {

            @Override
            public void actionPerformed(
                    java.awt.event.ActionEvent e) {

                if (!paused) {
                    selectedPlant = "PEASHOOTER";
                    statusMessage = "Selected: PEASHOOTER";
                    repaint();
                }
            }
        });

        // Key P: Pause or Resume
        inputMap.put(
                KeyStroke.getKeyStroke("P"),
                "pause");

        actionMap.put("pause", new AbstractAction() {

            @Override
            public void actionPerformed(
                    java.awt.event.ActionEvent e) {

                togglePause();
            }
        });
    }

    public void startGame() {
        if (controller.isWin() || controller.isGameOver()) {

            statusMessage = "Press Restart to play again.";

        } else {

            paused = false;

            controller.startGame();

            gameTimer.start();

            statusMessage = "Defend all five lanes!";
        }

        repaint();
    }

    public void togglePause() {

        if (!controller.isRunning()) {
            return;
        }

        if (paused) {

            paused = false;

            gameTimer.start();

            statusMessage = "Game resumed!";

        } else {

            paused = true;

            gameTimer.stop();

            statusMessage = "Game paused!";
        }

        repaint();
    }

    public void restartGame() {

        gameTimer.stop();

        controller.resetGame();

        paused = false;

        animationFrame = 0;

        hoverRow = -1;
        hoverCol = -1;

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

        GardenBackdrop.draw(g);

        drawHover(g);
        for (Plant p : controller.getPlants())
            drawPlant(g, p);
        for (Projectile p : controller.getProjectiles()) {

            int x = (int) p.getX();

            int y = TOP_BAR + p.getRow() * CELL_SIZE + 50;

            GardenArt.drawProjectile(g, x, y);
        }
        for (Zombie z : controller.getZombies())
            drawZombie(g, z);
        for (HitEffect effect : controller.getHitEffects()) {

            effect.draw(g);
        }
        for (SunEffect effect : controller.getSunEffects()) {
            effect.draw(g);
        }
       if (controller.isGameOver() || controller.isWin()) {
    drawEndScreen(g);
}
        if (paused) {
            drawPauseScreen(g);
        }
        g.dispose();
    }

    private void drawHover(Graphics2D graphics) {

        if (paused || hoverRow < 0 || hoverCol < 0) {
            return;
        }

        if (controller.isWin() || controller.isGameOver()) {
            return;
        }

        int x = hoverCol * CELL_SIZE;

        int y = TOP_BAR + hoverRow * CELL_SIZE;

        boolean occupied = false;

        // Check whether the cell already has a plant
        for (Plant p : controller.getPlants()) {

            if (p.getRow() == hoverRow
                    && (int) p.getX() / CELL_SIZE == hoverCol) {

                occupied = true;
                break;
            }
        }

        // Check available sun
        int cost;

        if (selectedPlant.equals("SUNFLOWER")) {
            cost = Sunflower.COST;
        } else {
            cost = Peashooter.COST;
        }

        boolean canPlant = !occupied && controller.getSunCount() >= cost;

        Graphics2D g = (Graphics2D) graphics.create();

        if (canPlant) {

            g.setColor(new Color(255, 255, 180, 70));

        } else {

            g.setColor(new Color(255, 60, 60, 75));
        }

        g.fillRoundRect(
                x + 3, y + 3,
                CELL_SIZE - 6, CELL_SIZE - 6,
                12, 12);

        // Cell border
        g.setStroke(new BasicStroke(3));

        if (canPlant) {
            g.setColor(new Color(255, 245, 160));
        } else {
            g.setColor(new Color(230, 65, 65));
        }

        g.drawRoundRect(
                x + 3, y + 3,
                CELL_SIZE - 6, CELL_SIZE - 6,
                12, 12);

        // Preview selected plant
        if (canPlant) {

            g.setComposite(
                    AlphaComposite.getInstance(
                            AlphaComposite.SRC_OVER, 0.45f));

            int centerX = x + CELL_SIZE / 2;
            int centerY = y + CELL_SIZE / 2;

            if (selectedPlant.equals("SUNFLOWER")) {

                GardenArt.drawSunflower(
                        g, centerX, centerY);

            } else {

                GardenArt.drawPeashooter(
                        g, centerX, centerY);
            }
        }

        g.dispose();
    }

    private void drawEndScreen(Graphics2D g) {

        boolean win = controller.isWin();

        // Dark overlay
        g.setColor(new Color(10, 20, 12, 175));

        g.fillRect(
                0, TOP_BAR,
                getWidth(), getHeight() - TOP_BAR);

        Color upper;
        Color lower;
        Color accent;

        if (win) {

            upper = new Color(66, 105, 48);
            lower = new Color(24, 49, 28);
            accent = new Color(255, 224, 110);

        } else {

            upper = new Color(115, 63, 49);
            lower = new Color(48, 29, 25);
            accent = new Color(255, 165, 135);
        }

        // Shadow
        g.setColor(new Color(0, 0, 0, 100));
        g.fillRoundRect(186, 216, 540, 280, 28, 28);

        // Result panel
        g.setPaint(new GradientPaint(
                0, 210, upper,
                0, 490, lower));

        g.fillRoundRect(180, 210, 540, 280, 28, 28);

        g.setColor(accent);
        g.drawRoundRect(180, 210, 540, 280, 28, 28);

        // Result icon
        if (win) {

            g.fillRoundRect(425, 228, 50, 38, 8, 8);
            g.fillRect(445, 260, 10, 18);
            g.fillRoundRect(430, 278, 40, 7, 5, 5);

            g.setStroke(new BasicStroke(4));

            g.drawArc(410, 232, 30, 28, 90, 180);
            g.drawArc(460, 232, 30, 28, -90, 180);

        } else {

            GardenArt.drawZombie(
                    g, 450, 260, false, 0);
        }

        // Result title
        g.setColor(accent);

        g.setFont(new Font(
                "SansSerif", Font.BOLD, 42));

        if (win) {
            centered(g, "VICTORY!", 450, 337);
        } else {
            centered(g, "GAME OVER", 450, 337);
        }

        g.setColor(Color.WHITE);

        g.setFont(new Font(
                "SansSerif", Font.PLAIN, 18));

        if (win) {
            centered(g, "Your garden is safe!", 450, 371);
        } else {
            centered(g, "The zombies reached your house.",
                    450, 371);
        }

        centered(
                g,
                "Zombies defeated: "
                        + controller.getDefeated()
                        + " / "
                        + GameController.TOTAL_ZOMBIES,
                450, 408);

        centered(
                g,
                "Remaining sun: " + controller.getSunCount(),
                450, 432);

        g.setColor(accent);

        centered(
                g,
                "Press Restart to play again",
                450, 465);
    }

    private void drawPauseScreen(Graphics2D g) {

        // Dark overlay
        g.setColor(new Color(10, 25, 15, 150));

        g.fillRect(
                0, TOP_BAR,
                getWidth(), getHeight() - TOP_BAR);

        // Shadow
        g.setColor(new Color(0, 0, 0, 100));

        g.fillRoundRect(
                235, 245, 440, 210, 25, 25);

        // Main panel
        g.setPaint(new GradientPaint(
                0, 235, new Color(56, 91, 53),
                0, 445, new Color(20, 42, 28)));

        g.fillRoundRect(
                230, 235, 440, 210, 25, 25);

        // Border
        g.setColor(new Color(226, 203, 111));

        g.drawRoundRect(
                230, 235, 440, 210, 25, 25);

        // Pause icon
        g.fillRoundRect(429, 255, 15, 36, 5, 5);
        g.fillRoundRect(456, 255, 15, 36, 5, 5);

        // Title
        g.setFont(new Font(
                "SansSerif", Font.BOLD, 36));

        centered(g, "GAME PAUSED", 450, 340);

        // Instructions
        g.setColor(Color.WHITE);

        g.setFont(new Font(
                "SansSerif", Font.PLAIN, 17));

        centered(g, "Take a break, gardener!", 450, 377);

        centered(g, "Press P or Pause to continue", 450, 410);
    }

    private void drawHeader(Graphics2D g) {

        // Header background
        g.setPaint(new GradientPaint(
                0, 0, new Color(48, 81, 52),
                0, TOP_BAR, new Color(18, 39, 28)));

        g.fillRect(0, 0, getWidth(), TOP_BAR);

        // Sun counter background
        g.setColor(new Color(15, 35, 23));
        g.fillRoundRect(10, 10, 130, 80, 15, 15);

        g.setColor(new Color(130, 155, 83));
        g.drawRoundRect(10, 10, 130, 80, 15, 15);

        // Sun rays
        g.setColor(new Color(255, 218, 75));

        for (int i = 0; i < 12; i++) {

            double angle = i * Math.PI / 6;

            int x1 = 37 + (int) (17 * Math.cos(angle));
            int y1 = 40 + (int) (17 * Math.sin(angle));

            int x2 = 37 + (int) (23 * Math.cos(angle));
            int y2 = 40 + (int) (23 * Math.sin(angle));

            g.drawLine(x1, y1, x2, y2);
        }

        // Sun icon
        g.setPaint(new GradientPaint(
                25, 25, new Color(255, 248, 140),
                49, 55, new Color(255, 174, 30)));

        g.fillOval(22, 25, 30, 30);

        // Available sun
        g.setFont(new Font("SansSerif", Font.BOLD, 26));
        g.setColor(new Color(255, 221, 100));

        g.drawString(
                String.valueOf(controller.getSunCount()),
                66, 49);

        g.setFont(new Font("SansSerif", Font.PLAIN, 12));
        g.setColor(new Color(220, 235, 200));

        centered(g, "AVAILABLE SUN", 75, 76);

        // Plant selection cards
        drawCard(g, 150, "Sunflower",
                Sunflower.COST, "SUNFLOWER");

        drawCard(g, 270, "Peashooter",
                Peashooter.COST, "PEASHOOTER");

        // Battle information
        g.setFont(new Font("SansSerif", Font.BOLD, 15));
        g.setColor(new Color(235, 245, 218));

        g.drawString(
                "Wave: " + controller.getSpawned()
                        + "/" + GameController.TOTAL_ZOMBIES,
                405, 23);

        g.drawString(
                "Defeated: " + controller.getDefeated(),
                650, 23);

        // Progress bar background
        g.setColor(new Color(10, 28, 19));
        g.fillRoundRect(405, 33, 475, 16, 10, 10);

        double progress = controller.getDefeated()
                / (double) GameController.TOTAL_ZOMBIES;

        int progressWidth = (int) (469 * progress);

        // Progress bar foreground
        g.setPaint(new GradientPaint(
                405, 35, new Color(180, 225, 95),
                880, 47, new Color(70, 155, 55)));

        g.fillRoundRect(
                408, 36, progressWidth, 10, 8, 8);

        // Status message
        g.setFont(new Font("SansSerif", Font.PLAIN, 14));
        g.setColor(new Color(215, 233, 195));

        g.drawString(statusMessage, 405, 76);
    }

    private void drawCard(Graphics2D g, int x,
            String name, int cost,
            String type) {

        boolean selected = type.equals(selectedPlant);

        boolean affordable = controller.getSunCount() >= cost;

        // Card shadow
        g.setColor(new Color(0, 0, 0, 80));
        g.fillRoundRect(x + 3, 17, 110, 72, 12, 12);

        // Card border
        if (selected) {
            g.setColor(new Color(255, 218, 80));
        } else {
            g.setColor(new Color(113, 142, 91));
        }

        g.fillRoundRect(x, 14, 110, 72, 12, 12);

        // Card background
        g.setPaint(new GradientPaint(
                x, 17, new Color(240, 224, 174),
                x, 83, new Color(174, 160, 111)));

        g.fillRoundRect(x + 3, 17, 104, 66, 10, 10);

        // Small plant image
        Graphics2D icon = (Graphics2D) g.create();

        icon.translate(x + 27, 49);
        icon.scale(0.55, 0.55);

        if (type.equals("SUNFLOWER")) {

            GardenArt.drawSunflower(icon, 0, 0);

        } else {

            GardenArt.drawPeashooter(icon, 0, 0);
        }

        icon.dispose();

        // Plant name
        g.setFont(new Font("SansSerif", Font.BOLD, 11));
        g.setColor(new Color(43, 65, 32));

        g.drawString(name, x + 51, 35);

        // Plant cost
        g.setFont(new Font("SansSerif", Font.BOLD, 18));

        g.drawString(
                String.valueOf(cost),
                x + 57, 59);

        // Dark overlay when not enough sun
        if (!affordable) {

            g.setColor(new Color(20, 25, 15, 115));

            g.fillRoundRect(
                    x + 3, 17, 104, 66, 10, 10);
        }

        if (selected) {

            g.setColor(new Color(255, 230, 110));
            g.drawRoundRect(x + 1, 15, 108, 70, 11, 11);
        }
    }

    private void drawPlant(Graphics2D g, Plant p) {

        int x = (int) p.getX();

        int y = TOP_BAR + p.getRow() * CELL_SIZE + 50;

        int sway = (int) (Math.sin(animationFrame * 0.1) * 3);

        if (p instanceof Sunflower) {

            GardenArt.drawSunflower(g, x + sway, y);

        } else {

            GardenArt.drawPeashooter(g, x, y + sway);
        }

        healthBar(
                g, x - 25, y + 40,
                50, p.getHealth(), 100);
    }

    private void drawZombie(Graphics2D g, Zombie z) {

        int x = (int) z.getX();

        int y = TOP_BAR + z.getRow() * CELL_SIZE + 50;

        boolean hasCone = false;

        if (z instanceof ConeheadZombie) {

            ConeheadZombie coneZombie = (ConeheadZombie) z;

            hasCone = coneZombie.hasCone();
        }

        GardenArt.drawZombie(
                g, x, y, hasCone, animationFrame);

        int maxHealth = 200;

        if (z instanceof ConeheadZombie) {
            maxHealth = 570;
        }

        healthBar(
                g, x - 25, y + 43,
                50, z.getHealth(), maxHealth);
    }

    private void healthBar(Graphics2D g, int x, int y, int w, int health, int max) {
        g.setColor(new Color(34, 63, 37));
        g.fillRoundRect(x, y, w, 5, 4, 4);
        g.setColor(new Color(237, 224, 112));
        g.fillRoundRect(x, y, (int) (w * Math.min(1.0, health / (double) max)), 5, 4, 4);
    }

    private void centered(Graphics2D g, String text, int x, int y) {
        g.drawString(text, x - g.getFontMetrics().stringWidth(text) / 2, y);
    }
}
