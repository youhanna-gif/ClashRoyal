import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MouseDeploymentController extends MouseAdapter {
    private ArenaBattlefield arena;
    private GamePanel gamePanel;
    private int selectedCardIndex = -1;

    private int hoverCol = -1;
    private int hoverRow = -1;
    private boolean isDragging = false;

    public MouseDeploymentController(ArenaBattlefield arena, GamePanel gamePanel) {
        this.arena = arena;
        this.gamePanel = gamePanel;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        hoverCol = e.getX() / ArenaBattlefield.TILE_WIDTH;
        hoverRow = e.getY() / ArenaBattlefield.TILE_HEIGHT;
        isDragging = true;
        gamePanel.repaint();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        hoverCol = e.getX() / ArenaBattlefield.TILE_WIDTH;
        hoverRow = e.getY() / ArenaBattlefield.TILE_HEIGHT;
        gamePanel.repaint();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        hoverCol = e.getX() / ArenaBattlefield.TILE_WIDTH;
        hoverRow = e.getY() / ArenaBattlefield.TILE_HEIGHT;
        if (hoverCol >= 0 && hoverCol < ArenaBattlefield.COLS
                && hoverRow >= 0 && hoverRow < ArenaBattlefield.ROWS) {
            System.out.println("Dropped at col=" + hoverCol + ", row=" + hoverRow);
        }
        isDragging = false;
        hoverCol = -1;
        hoverRow = -1;
        selectedCardIndex = -1;
        gamePanel.repaint();
    }
    public void renderGhostPreview(Graphics2D g) {
        if(!isDragging || hoverCol<0 || hoverCol >= ArenaBattlefield.COLS || hoverRow<0 || hoverRow >= ArenaBattlefield.ROWS ) {
            return;
        }
        int px = hoverCol * ArenaBattlefield.TILE_WIDTH;
        int py = hoverRow * ArenaBattlefield.TILE_HEIGHT;

        g.setColor(new Color(0, 255, 0, 120));
        g.fillRect(px, py, ArenaBattlefield.TILE_WIDTH, ArenaBattlefield.TILE_HEIGHT);
    }
}


