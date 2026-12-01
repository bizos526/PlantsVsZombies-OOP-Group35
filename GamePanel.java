import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class GamePanel extends JPanel {
    public static final int TOP_BAR = 100;
    public static final int CELL_SIZE = 100;

    private GameController controller;
    private Timer gameTimer;
    private String selectedPlant = "PEASHOOTER"; // Mặc định chọn Peashooter
    private String statusMessage = "";

    public GamePanel(GameController controller) {
        this.controller = controller;
        setPreferredSize(new Dimension(9 * CELL_SIZE, TOP_BAR + 5 * CELL_SIZE));

        // Game Loop: 30ms cập nhật 1 lần
        gameTimer = new Timer(30, e -> {
            controller.updateGame();
            repaint();
        });

        // Bắt sự kiện click chuột
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();

                if (y < TOP_BAR) {
                    // Click thanh chọn cây phía trên
                    if (x >= 150 && x <= 250) selectedPlant = "SUNFLOWER";
                    else if (x >= 270 && x <= 370) selectedPlant = "PEASHOOTER";
                } else {
                    // Click vào bãi cỏ 5x9
                    int row = (y - TOP_BAR) / CELL_SIZE;
                    int col = x / CELL_SIZE;
                    try {
                        controller.plantAt(row, col, selectedPlant);
                        statusMessage = "";
                    } catch (Exception ex) {
                        statusMessage = ex.getMessage(); // Hiển thị thông báo lỗi nhẹ
                    }
                }
                repaint();
            }
        });
    }

    public void startGame() {
        gameTimer.start();
    }

    public void restartGame() {
        controller.resetGame();
        statusMessage = "";
        gameTimer.restart();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // 1. Vẽ thanh công cụ phía trên
        g.setColor(new Color(101, 67, 33));
        g.fillRect(0, 0, getWidth(), TOP_BAR);
        g.setColor(Color.YELLOW);
        g.drawString("Sun: " + controller.getSunCount(), 20, 40);
        g.setColor(Color.WHITE);
        g.drawString("Dang chon: " + selectedPlant, 20, 70);
        g.drawString(statusMessage, 420, 50);

        // Vẽ 2 nút chọn cây giả lập trên thanh công cụ
        g.setColor(Color.ORANGE);
        g.fillRect(150, 15, 100, 70);
        g.setColor(Color.BLACK);
        g.drawString("Sunflower (50)", 160, 55);

        g.setColor(Color.GREEN);
        g.fillRect(270, 15, 100, 70);
        g.setColor(Color.BLACK);
        g.drawString("Peashooter (100)", 275, 55);

        // 2. Vẽ lưới bãi cỏ 5x9
        for (int r = 0; r < GameController.ROWS; r++) {
            for (int c = 0; c < GameController.COLS; c++) {
                g.setColor((r + c) % 2 == 0 ? new Color(110, 200, 80) : new Color(95, 185, 65));
                g.fillRect(c * CELL_SIZE, TOP_BAR + r * CELL_SIZE, CELL_SIZE, CELL_SIZE);
            }
        }

        // 3. Vẽ Plants, Zombies, Projectiles từ controller.getPlants(), getZombies()...
        // (Bạn dùng g.drawImage(...) hoặc vẽ hình khối đại diện trước để test logic)

        // 4. Vẽ thông báo Win / Lose
        if (controller.isGameOver()) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("GAME OVER!", 320, 350);
        } else if (controller.isWin()) {
            g.setColor(Color.YELLOW);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("YOU WIN!", 340, 350);
        }
    }
}
