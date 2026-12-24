class calculate{
    int add(int a,int b){
        return a+b;
    }
    int add (int a, int b,int c){
        return a+b+c;
    }
    double add(double a, double b){
        return a+b;
    }
    double add (int a,double b ){
        return a+b;
    }
    double add(double b,int a){
        return b+a;
    }
}
public class overloading {
    public static void main(String[] args) {
        calculate d=new calculate();
        System.out.println(d.add(5,6 ));
        System.out.println(d.add(7,6,8));
        System.out.println(d.add(8.6, 7.5));
        System.out.println(d.add(5, 6.8));
        System.out.println(d.add(9.8, 7));
    }
}
