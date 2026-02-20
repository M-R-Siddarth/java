public class FirstValue {
    static int getFirstValue(int[] arr) {
        return arr[0];
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        System.out.println(getFirstValue(nums));
    }
}