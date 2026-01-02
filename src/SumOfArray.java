public class SumOfArray {
 public static void main(String[] args) throws Exception {
        int [] sumArray = {12,23,45,50};
        int result = Sum(sumArray);
        System.out.println("The sum of the array is: " + result);
    }
    
    public static int Sum(int [] arr) {
        int sum = 0;
        for(int i = 0; i<arr.length; i++){
            sum += arr[i];
        }
        return sum;
    }
}
