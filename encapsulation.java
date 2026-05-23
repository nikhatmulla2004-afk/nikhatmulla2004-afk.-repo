
import java.util.jar.Attributes;

class employee{
    private String name;
    private int age;

    public String getName(){
        return name();

    }
    public void setName(String n){
        this.name = n;
    }
    public int getAge(){
        return age;
    }
    public void setAge(int a){
     this.age = a;
    }
}
public class encapsulation {
    public static void main(String[] args) {
        employee e1 = new employee();
        e1.setName("paras");
        e1.setAge("23");
        System.out.println("e1.getName()");
        System.out.println("e1.getAge()");
    }
}
