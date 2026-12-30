import java.awt.Color;
import java.awt.Graphics2D;
public class Tower extends ArenaEntity{
    public enum TowerType{
        KING,
        PRINCESS
    }
    private TowerType towerType;
    private int damage;
    private int range;

    public Tower(int x, int y, Player owner, TowerType towerType) {
        super(x, y, owner, towerType ==TowerType.KING?2400:1400);
        this.towerType = towerType;
        this.damage = (towerType == TowerType.KING) ? 60 : 50;
        this.range = 7;

    }
    public TowerType getTowerType() {
        return towerType;
    }
    @Override
    public boolean occupiesTiles() {
        return true;
    }

    @Override
    public void render(Graphics2D g) {
        int tileW = ArenaBattlefield.TILE_WIDTH;
        int tileH = ArenaBattlefield.TILE_HEIGHT;
        int totalW = getSize() * tileW;
        int totalH = getSize() * tileH;

        int px =(int) getX() *tileW;
        int py =(int) getY() *tileH;

        Color baseColor = getOwner().getIsBottomPlayer()
                ? new Color(41, 128, 185)
                : new Color(192, 57, 43);
        g.setColor(baseColor);
        g.fillRect(px+2, py+2, totalW -4, totalH-4);


        int padX = totalW / 4;
        int padY = totalH / 4;
        g.setColor(towerType == TowerType.KING ? new Color(241, 196, 15) : new Color(220, 220, 220));
        g.fillRect(px + padX, py + padY, tileW - padX * 2, tileH - padY * 2);

        g.setColor(Color.BLACK);
        g.drawRect(px + 2, py + 2, totalW - 4, totalH - 4);

    }

    @Override
    public void update(ArenaBattlefield arena) {
    }
    @Override
    public int getSize() {
        return (towerType == TowerType.KING) ? 2 : 1;
    }
}
