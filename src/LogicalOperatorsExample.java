public class LogicalOperatorsExample {
    public static void main(String[] args) {
        int age = 20;
        boolean hasTicket = true;

        if (age >= 18 && hasTicket) {
            System.out.println("You can enter the concert.");
        } else {
            System.out.println("Access denied.");
        }
    }
}
