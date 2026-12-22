public class std {
    String name = "Charu";
    void display(){
        System.out.println(name);
    }
    void show(std s){
        s.display();
    }
    void callDisplay(){
        show(this);
    }
    public static void main(String[] args) {
        std s1 = new std();
        s1.callDisplay();
    }
}
