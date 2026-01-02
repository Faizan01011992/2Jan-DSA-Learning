public class SortArray {
    public static void main(String[] args) throws Exception {
        int[] SortArray = { 34, 12, 5, 66, 23 };
        Sort(SortArray);
        System.out.print("The sorted array is: ");
        for (int i = 0; i < SortArray.length; i++) {
            System.out.print(SortArray[i] + " ");
        }
    }

    public static void Sort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    System.out.println("Swapping " + arr[j] + " and " + arr[j + 1]);
                    int temp = arr[j];
                    System.out.println("temp value: " + temp);
                    arr[j] = arr[j + 1];
                    System.out.println("arr[j] value: " + arr[j]);
                    arr[j + 1] = temp;
                    System.out.println("arr[j+1] value: " + arr[j + 1]);
                }
            }
        }
    }
}