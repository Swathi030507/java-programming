class vehicle{
    void sound(){
        System.out.println("Vehicle sound");
    }
}
class  car extends vehicle{
    @Override
    void sound(){
        System.out.println("Car sound");
    }
}
class bike extends vehicle{
    @Override 
    void sound(){
        System.out.println("bike Sound");
    }
}
class bus extends  vehicle{
    @Override
    void sound(){
        System.out.println("bus sound");
    }
}
public class q2 {
    public static void main(String[] args) {
        bus b=new  bus();
        vehicle v = new vehicle();
        car c = new car();
        bike d = new bike();
        v.sound();
        b.sound();
        c.sound();
        d.sound();
    }
}
