package LeetCode;

public class Permutation {

    static void permute(char[] arr, int left) {
        if (left == arr.length - 1) {
            System.out.println(String.valueOf(arr));
            return;
        }

        for (int i = left; i < arr.length; i++) {
            swap(arr, left, i);
            permute(arr, left + 1);
            swap(arr, left, i); // backtrack
        }
    }

    static void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        String s = "ABCD";
        permute(s.toCharArray(), 0);
    }
}