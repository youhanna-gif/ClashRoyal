import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ArenaBattlefield {
    public static final int COLS = 18;
    public static final int ROWS = 32;
    public static final int TILE_WIDTH = 35; //for now until we agree on a tile with a pixel that's compatible
    public static final int TILE_HEIGHT = 35; //for now until we agree on a tile with a pixel that's compatible
    private Tile grid[][]; //the layout of the battlefield screen
    private List<ArenaEntity> entities;
    private Player topPlayer;
    private Player bottomPlayer;

    public ArenaBattlefield(Player topPlayer, Player bottomPlayer) {
        this.bottomPlayer = bottomPlayer;
        this.topPlayer = topPlayer;
        this.entities = new ArrayList<ArenaEntity>();
        this.grid=new Tile[ROWS][COLS];
        initGrid();
        initTowers();
    }

private void initTowers() {
    // Top player (rows 0-14)
    addEntity(new Tower(8, 1, topPlayer, Tower.TowerType.KING));       // 2x2: cols 8-9, rows 1-2
    addEntity(new Tower(3, 6, topPlayer, Tower.TowerType.PRINCESS));   // 1x1: exact mirror of 14
    addEntity(new Tower(14, 6, topPlayer, Tower.TowerType.PRINCESS));

    // Bottom player (rows 17-31)
    addEntity(new Tower(8, 29, bottomPlayer, Tower.TowerType.KING));   // 2x2: cols 8-9, rows 29-30
    addEntity(new Tower(3, 25, bottomPlayer, Tower.TowerType.PRINCESS));
    addEntity(new Tower(14, 25, bottomPlayer, Tower.TowerType.PRINCESS));
}
    public void initGrid(){
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                TileType type= TileType.GROUND;
                if (row == 15 ||row == 16) {
                    if (col == 3||col ==4 || col==13||col==14) {
                        type= TileType.BRIDGE;
                    }else {type =TileType.WATER;}
                }
                grid[row][col]=new Tile(row,col,type);
                }
            }        
        }


    public Tile getTileAt(double x, double y) {
        if (x < 0 || x >= COLS || y < 0 || y >= ROWS) {

            return null;
        }
        return grid[(int) y][(int) x];
    }

    public boolean isValidPlacement(int x, int y, Player player) {
        Tile tile = getTileAt(x, y);
        if (tile == null || !tile.isGround() ||tile.getOccupant() != null ) {
            return false;
        }
        if (player.getIsBottomPlayer()) {
            return y >= 17;
        } else {
            return y <= 14;
        }
    }

    public void addEntity(ArenaEntity entity) {
        entities.add(entity);
        if (entity.occupiesTiles()) {
            int size = entity.getSize();
            for (int dy = 0; dy < size; dy++) {
                for (int dx = 0; dx < size; dx++) {
                    Tile tile = getTileAt((int) (entity.getX() + dx), (int) (entity.getY() + dy));
                    if (tile != null) {
                        tile.setOccupant(entity);
                    }
                }
            }
        }
        }

    public List<ArenaEntity> getEntities() {
        return entities;
    }
    public void update() {
        for (int i = entities.size() - 1; i >= 0; i--) {
            ArenaEntity entity = entities.get(i);
            if (!entity.isAlive()) {
                if (entity.occupiesTiles()) {
                    int size = entity.getSize();
                    for (int dy = 0; dy < size; dy++) {
                        for (int dx = 0; dx < size; dx++) {
                            Tile tile = getTileAt(entity.getX() + dx, entity.getY() + dy);
                            if (tile != null && tile.getOccupant() == entity) {
                                tile.setOccupant(null);
                            }
                        }
                    }
                }
                entities.remove(i);
            } else {
                entity.update(this);
            }
        }
    }

    public void render(Graphics2D g) {
        // 1. Draw all 32 x 18 tiles
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                Tile tile = grid[row][col];
                int px = col * TILE_WIDTH;
                int py = row * TILE_HEIGHT;

                if (tile.getType() == TileType.WATER) {
                    g.setColor(new Color(52, 152, 219)); // River blue
                } else if (tile.getType() == TileType.BRIDGE) {
                    g.setColor(new Color(160, 110, 60)); // Wooden bridge
                } else {
                    boolean darkGrass = (row + col) % 2 == 0;
                    g.setColor(darkGrass ? new Color(110, 175, 75) : new Color(120, 185, 85));
                }

                g.fillRect(px, py, TILE_WIDTH, TILE_HEIGHT);
                g.setColor(new Color(0, 0, 0, 40));
                g.drawRect(px, py, TILE_WIDTH, TILE_HEIGHT);
            }
        }

        // 2. Draw all live entities once on top of the grid
        for (ArenaEntity entity : entities) {
            if (entity.isAlive()) {
                entity.render(g);
            }
        }

    }
    }
