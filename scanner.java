
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the Value of N:");
        int n = scanner.nextInt();
        int sum=0;
        for(int i=1; i<=n; i++){
            sum += i;
            System.out.println("the sum from 1 to" + n + "is:" + sum);
            scanner.close();
        }
    }
}
