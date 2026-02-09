public class maxmin {
    public static void main(String[] args) {
        int[] arr = {2,6,7,5,1};
        int max = arr[0],min = arr[0];
        for (int x : arr) {
            if (x > max) max = x;
            if (x < min) min = x;
        }
        System.out.println("Maximum value: " + max);
        System.out.println("Minimum value: " + min);
    }
}
