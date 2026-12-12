import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {
    public GameFrame() {
        setTitle("Plants vs. Zombies | Group 35");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());
        GameController controller = new GameController();
        GamePanel gamePanel = new GamePanel(controller);
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        controlPanel.setBackground(new Color(26, 43, 34));
        JButton startBtn = new JButton("Start");
        JButton restartBtn = new JButton("Restart");
        startBtn.addActionListener(e -> gamePanel.startGame());
        restartBtn.addActionListener(e -> gamePanel.restartGame());
        controlPanel.add(startBtn);
        controlPanel.add(restartBtn);
        add(gamePanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GameFrame::new);
    }
}
