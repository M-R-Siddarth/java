public class GymnasticsScore {
    public static void main(String[] args) {
        double max = Double.parseDouble(args[0]);
        double min = max;
        double sum = 0;

        for (int i = 0; i < 6; i++) {
            double score = Double.parseDouble(args[i]);
            sum += score;
            if (score > max) max = score;
            if (score < min) min = score;
        }

        double average = (sum - max - min) / 4;
        System.out.println("Final Score: " + average);

    }
}
