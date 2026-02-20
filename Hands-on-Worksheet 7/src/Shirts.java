class Shirt {
    int collarSize;
    int sleeveLength;
    String material = "cotton";

    // Constructor
    Shirt(int c, int s) {
        collarSize = c;
        sleeveLength = s;
    }

    void displayDetails() {
        System.out.println("Collar: " + collarSize +
                ", Sleeve: " + sleeveLength +
                ", Material: " + material);
    }
}

public class Shirts {
    public static void main(String[] args) {
        Shirt s1 = new Shirt(38, 30);
        Shirt s2 = new Shirt(40, 32);
        Shirt s3 = new Shirt(42, 34);

        s1.displayDetails();
        s2.displayDetails();
        s3.displayDetails();
    }
}