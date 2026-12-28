public class Question01 {
    public static void main(String[] args) {

        int usage = 65;

        double usageCharge = 0;
        double levy = 0;
        double rebate = 0;

        if (usage <= 20) {
            usageCharge = usage * 15;
        } 
        else if (usage <= 50) {
            usageCharge = (20 * 15) + (usage - 20) * 28;
        } 
        else {
            usageCharge = (20 * 15) + (30 * 28)
                    + (usage - 50) * 42;
        }

        if (usage < 15) {
            rebate = 100;
        }

        if (usage > 60) {
            levy = usageCharge * 0.12;
        }

        double total = usageCharge + levy - rebate;

        System.out.printf("Usage Charge: Rs %.2f%n", usageCharge);
        System.out.printf("Levy (12%%): Rs %.2f%n", levy);
        System.out.printf("Total: Rs %.2f%n", total);
    }
}