class Animal{
    void sound(){
        System.out.println("Animal make a  sound");
    }
}
class Dog  extends Animal{
    @Override
    void sound(){
        System.out.println("Dog bark");
    }
}
class Cat extends Animal{
    @Override 
    void sound(){
        System.out.println("Cat meow");
    }
}
public class overriding {
    public static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();
        d.sound();
        c.sound();
    }
    
}
