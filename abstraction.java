 abstract class Animal{
     abstract void sound();
 }
class Dog extends Animal{
    @Override 
    void sound(){
        System.out.println("Dog barks");
    }
}
class cat extends Animal{
    @Override 
    void sound(){
        System.out.println("Cat Meows");
    }
}
public class abstraction {
        public static void main(String[] args) {
            Dog d = new Dog();
            cat c = new cat();
            d.sound();
            c.sound();
        }
}
