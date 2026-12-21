
public class Question04 {
    public static void main(String[] args) {

        int[] tags = {3, 1, 3, 2, 1, 3, 4};

        for (int i = 0; i < tags.length; i++) {

            boolean alreadyCounted = false;

            // Check whether the number appeared earlier
            for (int j = 0; j < i; j++) {
                if (tags[i] == tags[j]) {
                    alreadyCounted = true;
                    break;
                }
            }

            // Skip duplicate numbers
            if (alreadyCounted) {
                continue;
            }

            int count = 0;

            // Count occurrences of the current number
            for (int j = 0; j < tags.length; j++) {
                if (tags[i] == tags[j]) {
                    count++;
                }
            }

            System.out.println(tags[i] + " -> "
                    + count + " player(s)");
        }
    }
}
