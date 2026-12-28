public class Question04 {
    public static void main(String[] args) {

        int[] arr = {1, 7, 3, 6, 5, 6};

        int total = 0;

        // Calculate total sum
        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
        }

        int leftSum = 0;
        boolean found = false;

        // Find equilibrium position
        for (int i = 0; i < arr.length; i++) {

            int rightSum = total - leftSum - arr[i];

            if (leftSum == rightSum) {

                System.out.println("Balance Point: Slot "
                        + (i + 1) + " (Weight: "
                        + arr[i] + ")");

                found = true;
                break;
            }

            leftSum += arr[i];
        }

        if (!found) {
            System.out.println("No Balance Point");
        }
    }
}