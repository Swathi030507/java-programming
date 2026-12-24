abstract class  fruit{
    String fruit;
    fruit(String fruit){
        this.fruit=fruit;
    }
    abstract void yummyfruit();
}
class Avocado extends fruit{

     Avocado() {
        super("Avocado");
    }
    @Override 
    void yummyfruit(){
        System.out.println("Buying "+ fruit);
        System.out.println("Smash "+fruit);
        System.out.println("Added into "+fruit+" salad  is ready");
    }    
}
class papaya extends fruit{

    public papaya() {
        super("papaya");
    }
    @Override 
    void yummyfruit(){
        System.out.println("buying "+fruit);
        System.out.println("cuttimg "+fruit);
        System.out.println(fruit+" fruit bowl is ready ");
    }
}
public class Fruit1 {
    public static void main(String[] args) {
        fruit f1 = new Avocado();
        fruit f2 = new papaya();
        f1.yummyfruit();
        System.out.println();
        f2.yummyfruit();
    }
}
