class Shape{
    void area(){
        System.out.println("Area of Shape ");
    }
}
class Triangle extends shape{
    @Override
    void area(){
        System.out.println("Area of triangle");
    }
}

public class polymorphismImp {
    public static void main(String[] args) {
        Triangle t1 = new Triangle();
        t1.area();
    }
    
}
