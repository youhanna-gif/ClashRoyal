import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Player {
    private double elixir;
    private String name;
    private int crowns;
    private boolean isBottomPlayer;
    private List<Card> hand;
    private Queue<Card> drawQueue;

    public Player(double elixir, String name, int crowns, boolean isBottomPlayer,List<Card> deck){
        this.elixir=elixir;
        this.name=name;
        this.crowns= crowns;
        this.isBottomPlayer=isBottomPlayer;
        this.hand = new ArrayList<Card>();
        this.drawQueue=new LinkedList<Card>();


        for (int i=0;i<8;i++){
            if(i<4){
                hand.add(deck.get(i));
            } else{
                drawQueue.add(deck.get(i));
            }
        }
    }
    public double getElixir(){
        return elixir;
    }
    public int getCrowns(){
        return crowns;
    }
    public boolean getIsBottomPlayer(){
        return isBottomPlayer;
    }
    public List<Card> getHand(){
        return hand;
    }
    public Queue<Card> getDrawQueue(){
        return drawQueue;
    }
    public Card getNextCard(){
        return drawQueue.peek();
    }
    public void playCard(Card card){
        int cardSlots = getHand().indexOf(card);
        if (cardSlots !=-1 && elixir>= card.getElixirCost()){
            elixir-=card.getElixirCost();
            drawQueue.offer(card);
            hand.set(cardSlots, drawQueue.poll());
        }
    }

}
