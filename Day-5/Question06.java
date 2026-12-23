public class Question06 {
    public static void main(String[] args) {

        int mark1 = 92;
        int mark2 = 88;
        int mark3 = 90;

        int total = mark1 + mark2 + mark3;

        double percentage = total / 3.0;
        double score = percentage / 10.0;

        String standing;

        if (mark1 < 40 || mark2 < 40 || mark3 < 40) {

            standing = "Fail";

        } else if (score >= 8.5 &&
                   mark1 >= 50 &&
                   mark2 >= 50 &&
                   mark3 >= 50) {

            standing = "First Division with Distinction";

        } else if (score >= 6.0) {

            standing = "First Division";

        } else if (score >= 4.0) {

            standing = "Pass";

        } else {

            standing = "Fail";
        }

        System.out.printf("Percentage: %.2f%% | ", percentage);
        System.out.printf("Score: %.2f/10 | ", score);
        System.out.println("Standing: " + standing);
    }
}