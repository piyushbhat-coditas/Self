package Pract;

public class abcd {
    public static void main(String[] args) {

        int[] arr = {1,4,5,9,2,3,7,6,8};
        int sumEven=0;
        int subtractOdd=0;
        boolean firstOdd = true;

        for(int i=0; i<arr.length;i++) {
            if (arr[i] % 2 == 0) {
                sumEven += arr[i];
            }
            else{
                if (firstOdd){
                    subtractOdd = arr[i];
                    firstOdd=false;
                }
                else {
                    subtractOdd-=arr[i];
                }
            }
        }
        System.out.println("Sum of even numbers are : " + sumEven);
        System.out.println("Sum of odd numbers are : " + subtractOdd);
    }
}
