public class Main {

    // defining the enum inside the class
    public enum Season {
        WINTER, SPRING, SUMMER, FALL
    }

    // main method
    public static void main(String[] args) {

        // printing all enum values
        for (Season s : Season.values()) {
            System.out.println(s);
        }

        System.out.println("Value of WINTER is: " + Season.valueOf("WINTER"));
        System.out.println("Index of WINTER is: " + Season.valueOf("WINTER").ordinal());
        System.out.println("Index of SUMMER is: " + Season.valueOf("SUMMER").ordinal());
    }
}
