class fruits{
    void display(){
        System.out.println("I Like all fruits");
    }
}
class juice extends  fruits{
    void displayjuice(){
        System.out.println("juice are prepared by fruits");
    }
}
class icecream extends juice{
    void displayicecream(){
        System.out.println("Icecream flavour of fruits should be made by extract juice.");
    }
}
public class multilevel {
    public static void main(String[] args) {
            icecream i = new icecream();
            i.display();
            i.displayjuice();
            i.displayicecream();
    }
}
