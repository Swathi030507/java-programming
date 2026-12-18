public class area {
    void calculatearea(double radius) {
        double area = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + area);
    }
    void calculatearea(double length, double breadth) {
        double area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }
    void calculatearea(int side) {
        int area = side * side;
        System.out.println("Area of Square: " + area);
    }

    public static void main(String[] args) {

        area obj = new area();

        obj.calculatearea(5.0);      
        obj.calculatearea(10.0, 5.0); 
        obj.calculatearea(4);       
    }
}


