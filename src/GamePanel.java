import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import javax.swing.Timer;

public class GamePanel extends JPanel {
    private ArenaBattlefield arena;
    private Player bottomPlayer;
    private Player topPlayer;
    private MouseDeploymentController deploymentController;
    private Timer gameLoop;

    public GamePanel(ArenaBattlefield arena, Player bottomPlayer, Player topPlayer) {
        this.arena = arena;
        this.bottomPlayer = bottomPlayer;
        this.topPlayer = topPlayer;

        int width = ArenaBattlefield.COLS* ArenaBattlefield.TILE_WIDTH;
        int height = ArenaBattlefield.ROWS* ArenaBattlefield.TILE_HEIGHT;
        setPreferredSize(new Dimension(width,height));

        deploymentController =new MouseDeploymentController(arena,this);
        addMouseListener(deploymentController);
        addMouseMotionListener(deploymentController);

        gameLoop = new Timer(16, e -> {
            arena.update();
            repaint();
        });
        gameLoop.start();
    }
    @Override
    protected void paintComponent(Graphics g) {
        super   .paintComponent(g); // clears the last frame before drawing the new one

        // Reference cast: upgrades Graphics to Graphics2D
        Graphics2D g2d = (Graphics2D) g;

        arena.render(g2d);
        deploymentController.renderGhostPreview(g2d);

        g2d.setColor(Color.WHITE);
        g2d.drawString("Elixir " +bottomPlayer.getElixirManager().getDisplayElixir(),10 ,20);

    }
    public Player getBottomPlayer() {
        return bottomPlayer;
    }

    public Player getTopPlayer() {
        return topPlayer;
    }
}
