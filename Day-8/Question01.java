import java.util.ArrayList;

public class Question01 {
    public static void main(String[] args) {

        int num = 360;

        ArrayList<Integer> factors = new ArrayList<>();

        for (int divisor = 2;
            divisor <= Math.sqrt(num); divisor++) {

            while (num % divisor == 0) {

                factors.add(divisor);

                num = num / divisor;
            }
        }

        if (num > 1) {
            factors.add(num);
        }

        System.out.println("Prime Factors of 360: " + factors);
    }
}