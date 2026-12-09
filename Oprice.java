public class Oprice {
    public static void main(String[] args) {
        int[] arr = {-5, 2, 3, -1, 4, -8, 6};
        int currentSum = arr[0];
        int maxSum = arr[0];
        int start = 0, end = 0, temp = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > currentSum + arr[i]) {
                currentSum = arr[i];
                temp = i;
            } else {
                currentSum += arr[i];
            }
            if (currentSum > maxSum) {
                maxSum = currentSum;
                start = temp;
                end = i;
            }
        }
        System.out.println("Maximum Profit: " + maxSum);
        System.out.print("Subarray: ");
        for (int i = start; i <= end; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}