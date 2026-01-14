import java.sql.SQLOutput;

public class Apple extends Fruit{
    private String color;

    public Apple(boolean canConsume, int quantity, boolean hasSeeds, String color){
        super(canConsume, quantity, hasSeeds);
        this.color = color;
    }
    public String getColor(){
        return color;
    }
    public void setColor(String color){
        if(color == null || color.isEmpty())
            return;
        this.color = color;
    }
// we inherited String, but are overriding the method here (replacing it)
    public String toString(){
        return "" + color;
    }
    public void eat(){
        System.out.println("You ate the apple");
    }
    public void eat(boolean today){
        if(today) System.out.println("You ate the apple today");
        else System.out.println("You ate the apple another day");
    }
    public void eat(int times){
        for(int i = 0; i< times; i++){
            System.out.println("Crunch");
        }
    }
    public void eat(boolean rushed, int times){
        for(int i = 0; i < times; i++){
            //ternary statement
            String todayStr = rushed == true ? "(I was rushed)" : "";
            System.out.println("You ate some of the apple "+todayStr);
        }
    }
    public void smell(){
        System.out.println("smells like an apple");
    }
}
