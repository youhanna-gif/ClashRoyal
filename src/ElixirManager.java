import javax.swing.Timer;

public class ElixirManager {
    private Timer regenTimer;
    public static final double MAX_ELIXIR =10;
    public static final double NORMAL_INTERVAL=2.8;
    public static final double DOUBLE_INTERVAL=1.4;
    private double currentElixir = 5;
    private boolean isDoubleElixir = false;
    public ElixirManager(){
        regenTimer = new Timer(100,e ->  {
            double interval;
            if(isDoubleElixir){
                interval = DOUBLE_INTERVAL;
            }else {
                interval = NORMAL_INTERVAL;
            }
            currentElixir=Math.min(MAX_ELIXIR,currentElixir+(0.1/interval));
        });
    }

    public void start(){
        regenTimer.start();
    }
    public void stop(){
        regenTimer.stop();
    }
    public boolean canAfford(int cost) {
        if(cost<=currentElixir){
            return true;
        }else {
            return false;
        }
    }
    public boolean spend(int cost) {
    if (canAfford(cost)) {
        currentElixir -= cost;
        return true;
    }else  {
        return false;
    }
    }
    public void setDoubleElixir(boolean active){
        this.isDoubleElixir = active;
    }
    public double getCurrentElixir(){
        return currentElixir;
    }
    public int getDisplayElixir(){
        return (int)currentElixir;
    }

}
