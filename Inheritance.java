class Shape {

    void area(){
        System.out.println("Area of shape");
    }
}

class Triangle extends Shape {
    void area(){
        System.out.println("Area of Triangle");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Triangle t1 = new Triangle();  // fixed here
        t1.area();
    }
}