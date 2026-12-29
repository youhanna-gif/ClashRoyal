public class Tile {
    private int row;
    private int column;
    private TileType tile;
    private ArenaEntity occupant;

    public Tile (int row, int column, TileType tile) {
        this.row = row;
        this.column = column;
        this.tile = tile;
    }
    public boolean isWalkable(){
        if (this.tile != TileType.WATER){
            return true;
        }
        else {return false;}
}
    public boolean isGround(){
        if (tile == TileType.GROUND){
            return true;
        }else{return false;}

}
    public TileType getType(){
        return tile;
    }
    public void setOccupant(ArenaEntity occupant){
        this.occupant= occupant;
    }
    public ArenaEntity getOccupant(){
        return occupant;
    }
}
