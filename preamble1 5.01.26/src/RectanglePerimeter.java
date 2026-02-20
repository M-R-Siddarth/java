public class RectanglePerimeter {
    static int findPerimeter(int length, int width) {
        return 2 * (length + width);
    }

    public static void main(String[] args) {
        System.out.println(findPerimeter(6, 7));
    }
}