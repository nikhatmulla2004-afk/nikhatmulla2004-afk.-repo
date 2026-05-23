public class avgEle{
public static void main(String[] args) {
    int arr[]={10,30,28,50,45};
    int n =arr.length;
     int sum=0;
     for(int i=0; i<=n; i++){
      sum += arr[i] ;
     }
     int avg = sum/n;
     System.out.println("the average of given num " + "avg");
    
}
}