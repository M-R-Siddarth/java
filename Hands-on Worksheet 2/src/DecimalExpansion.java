import java.util.HashMap;
import java.util.Map;


public class DecimalExpansion {
    public static void main(String[] args) {
        int p = Integer.parseInt(args[0]);
        int q = Integer.parseInt(args[1]);

        Map<Integer, Integer> map = new HashMap<>();
        StringBuilder result = new StringBuilder();

        int integerPart = p / q;
        int remainder = p % q;

        result.append(integerPart).append(".");

        int index = 0;
        while (remainder != 0 && !map.containsKey(remainder)) {
            map.put(remainder, index++);
            remainder *= 10;
            result.append(remainder / q);
            remainder %= q;
        }

        if (remainder != 0) {
            int start = map.get(remainder);
            result.insert(result.indexOf(".") + 1 + start, "(");
            result.append(")");
        }

        System.out.println(result);
    }
}
