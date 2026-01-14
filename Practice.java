public class Practice {
    public static void main(String[] args){
        Apple apple = new Apple(true,1,true,"red");
        System.out.println(apple.toString());
        apple.setColor("yellowish red");
        System.out.println(apple.toString());
        apple.eat();
        apple.eat(false);
        apple.eat(5);
        apple.eat(false,5);
        apple.eat(true,2);
        apple.smell();
        apple.sniff();
        
    }
}
