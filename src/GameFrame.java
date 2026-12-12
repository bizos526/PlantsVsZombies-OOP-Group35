import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {

    public GameFrame() {

        setTitle("Plants vs. Zombies - Garden Deluxe | Group 35");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setResizable(false);

        setLayout(new BorderLayout());

        // Create game objects
        GameController controller = new GameController();

        GamePanel gamePanel = new GamePanel(controller);

        // Create control panel
        JPanel controlPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 9)
        );

        controlPanel.setBackground(
                new Color(20, 39, 27)
        );

        // Create buttons
        JButton startBtn = createButton(
                "START",
                new Color(76, 139, 53)
        );

        JButton pauseBtn = createButton(
                "PAUSE / RESUME",
                new Color(68, 104, 141)
        );

        JButton restartBtn = createButton(
                "RESTART",
                new Color(151, 102, 43)
        );

        pauseBtn.setPreferredSize(
                new Dimension(170, 36)
        );

        // Button events
        startBtn.addActionListener(
                e -> gamePanel.startGame()
        );

        pauseBtn.addActionListener(
                e -> gamePanel.togglePause()
        );

        restartBtn.addActionListener(
                e -> gamePanel.restartGame()
        );

        // Add buttons to control panel
        controlPanel.add(startBtn);
        controlPanel.add(pauseBtn);
        controlPanel.add(restartBtn);

        // Add panels to game window
        add(gamePanel, BorderLayout.CENTER);

        add(controlPanel, BorderLayout.SOUTH);

        pack();

        setLocationRelativeTo(null);

        setVisible(true);
    }

    // Create a styled button
    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(
                new Font("SansSerif", Font.BOLD, 14)
        );

        button.setForeground(Color.WHITE);

        button.setBackground(color);

        button.setPreferredSize(
                new Dimension(130, 36)
        );

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setOpaque(true);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        return button;
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(GameFrame::new);
    }
}