class fruit{
    String name="Avacado";
}
class juice extends fruit {
    String name="Muskmelon Juice";
    void display(){
        System.out.println(name);
        System.out.println(super.name);
    }
}
public class superkey {
        public static void main(String[] args) {
            juice c =new juice();
            c.display();
        }   
}
