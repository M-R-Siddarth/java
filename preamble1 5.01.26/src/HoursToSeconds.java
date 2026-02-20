public class HoursToSeconds {
    static int howManySeconds(int hours) {
        return hours * 3600;
    }

    public static void main(String[] args) {
        System.out.println(howManySeconds(2));
    }
}