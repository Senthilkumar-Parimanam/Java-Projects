package LeetCode;

public class PowerOfTwo {

    public static void main(String[] args) {
        int negativeNumber = 1 << 31;
        int positiveNumber = (negativeNumber +1 ) * -1;
        System.out.println(" value :: " + negativeNumber);
        System.out.println(" value :: " + positiveNumber);
    }
}
