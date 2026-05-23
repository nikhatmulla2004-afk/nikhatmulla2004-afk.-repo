import java.util.Scanner;
 public class Main {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        System.out.println("enter your table number:");
        int n = scanner.nextInt();
        System.out.println("multiplication table for"+ n +":");
        for (int i=1; i<=10; i++){
            System.out.println(n + "*" + i + "=" + (n*i));
            scanner.close();
        }
    }
    
}
