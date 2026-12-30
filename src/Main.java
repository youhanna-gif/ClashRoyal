import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            Player bottomPlayer = new Player(5.0, "Player 1", 0, true, new ArrayList<>());
            Player topPlayer = new Player(5.0, "Player 2", 0, false, new ArrayList<>());

            // Notice the opposite player orders between these two constructors
            ArenaBattlefield arena = new ArenaBattlefield(topPlayer, bottomPlayer);
            GamePanel gamePanel = new GamePanel(arena, bottomPlayer, topPlayer);

            JFrame frame = new JFrame("Clash Royale");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.add(gamePanel);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}