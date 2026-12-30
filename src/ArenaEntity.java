import java.awt.*;

public abstract class ArenaEntity implements Attackable {
    protected double x;            //the placement of the Entity(card) in the x axis
    protected double y;            //the placement of the Entity(card) in the y axis
    protected Player owner;     //this will give the ownership of the Entity either it's the Player or the BotAI(opponent)
    protected int hp;    //The hp that the entity have that's changing throughout that decrease by taking damage

    public ArenaEntity(int x, int y,Player owner, int hp ){
        this.x=x;
        this.y=y;
        this.owner=owner;
        this.hp =hp;
    }
    public boolean occupiesTiles() {
        return false;
    }
    public int getSize() {
        return 1;
    }
    @Override
    public void takeDamage(int amount){     //gives the new updated hp when taking damage
        this.hp -=amount;
    }
    @Override
    public boolean isAlive(){               //checks whether the Entity is alive or not to remove it if false
        if (hp>0){
            return true;
        }else {
            return false;
        }
    }
    public double getX(){
        return x;
    }
    public double getY(){
        return y;
    }

    public Player getOwner() {
        return owner;
    }

    public int getHp() {
        return hp;
    }
    public abstract void update(ArenaBattlefield arena);//this is used to update every subclass of ArenaEntity
    public abstract void render(Graphics2D g);

}
