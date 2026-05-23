public class averagEle {
    public static void main(String[] args) {
        int[] arr = {12,13,14,15,16};
         int length = arr.length;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
 
        double average = sum / length;
         
        System.out.println("Average of array : "+average);
 
    }
 
}
