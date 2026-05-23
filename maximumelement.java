public class maximumelement {
    public static void main(String[] args) {
         
        int arr[] = { 232, 45, 3,4,67,89,65,34,34};

        int maxEle = arr[0];
        for(int i=0; i<arr.length; i++)
            if(maxEle < arr[i]){
                maxEle = arr[i];

            }
          System.out.println("max nu in arr:" +maxEle);

    }
}
