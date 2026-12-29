public abstract class Card {
    private final String name;
    private final int elixirCost;

    public Card(String name,int elixirCost){
        this.name=name;
        this.elixirCost=elixirCost;
    }
    public String getName(){
        return name;
    }

    public int getElixirCost() {
        return elixirCost;
    }
}
