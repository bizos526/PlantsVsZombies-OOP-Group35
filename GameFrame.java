import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {
    public GameFrame() {
        setTitle("Plants vs. Zombies - Java OOP");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        GameController controller = new GameController();
        GamePanel gamePanel = new GamePanel(controller);

        // Thanh chứa nút Start và Restart
        JPanel controlPanel = new JPanel();
        JButton startBtn = new JButton("Start");
        JButton restartBtn = new JButton("Restart");

        startBtn.addActionListener(e -> gamePanel.startGame());
        restartBtn.addActionListener(e -> gamePanel.restartGame());

        controlPanel.add(startBtn);
        controlPanel.add(restartBtn);

        add(gamePanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null); // Căn giữa màn hình
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GameFrame::new);
    }
}
