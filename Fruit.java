public class Fruit extends Edible{
    private boolean hasSeeds;
        //Rule #1: If you don't add a constructor, a default is provided
    public Fruit(boolean canConsume, int quantity, boolean hasSeeds){
        //Rule # 2: If you don't call super(), its call for you
        super(canConsume, quantity);
        this.hasSeeds = hasSeeds;
    }

    public boolean getHasSeeds(){
        return hasSeeds;
    }

    public void setHasSeeds(){
        if(hasSeeds == false)
            return;
        this.hasSeeds = hasSeeds;
    }

    public String toString(){
        return "" + hasSeeds;
    }


}
