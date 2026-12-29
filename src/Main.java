import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class Main extends JPanel {
    private ArenaBattlefield arena;

    public Main(ArenaBattlefield arena) {
        this.arena = arena;
        setPreferredSize(new Dimension(
                ArenaBattlefield.COLS * ArenaBattlefield.TILE_WIDTH,
                ArenaBattlefield.ROWS * ArenaBattlefield.TILE_HEIGHT
        ));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        arena.render((Graphics2D) g);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Arena Battle");
        ArenaBattlefield arena = new ArenaBattlefield(null, null);

        frame.add(new Main(arena));
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}