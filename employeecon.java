public class employeecon {
    String name ;
    int age ;
    int salary ;

    employeecon(String n, int a , int s){
        name = n;
        age = a;
        salary = s;
    }

    void show(employeecon e){
        System.out.println("Employee name : " + name);
        System.out.println("Employee age : " + age);
        System.out.println("Employee salary : " + salary);
    }

    void callDisplay(){
        show(this);
    }
    public static void main(String[] args) {
        employeecon e1 = new employeecon("Anu", 20, 10000);
        e1.callDisplay();
    }
}
