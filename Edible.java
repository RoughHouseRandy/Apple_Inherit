public class Edible {
    private boolean canConsume;
    private int quantity;

    public Edible(boolean canConsume, int quantity){
        this.canConsume = canConsume;
        this.quantity = quantity;
    }
    public String getCanConsume(){
        return "" + canConsume;
    }
    public void setCanConsume(boolean canConsume){
        this.canConsume = canConsume;
    }

    public void setQuantity(int quantity){
        this.quantity = quantity;
    }

    public String toString(){
        return "" + canConsume + " " + quantity;
    }
    public void sniff(){
        System.out.println("the aroma is all right");
    }

}
