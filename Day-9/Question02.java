public class Question02 {
    public static void main(String[] args) {

        int paid = 2000;
        int fare = 637;

        int change = paid - fare;

        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        System.out.println("Change Owed: Rs " + change);

        for (int denomination : denominations) {
            int count = change / denomination;

            if (count > 0) {
                System.out.print(denomination + "x" + count + " | ");
            }

            change = change % denomination;
        }
    }
}