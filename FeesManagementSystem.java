import java.util.Scanner;

public class FeesManagementSystem {
      public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentSection studentSection = new StudentSection();
        FeesSection feesSection = new FeesSection();
        CashierSection cashierSection = new CashierSection();
        PaymentSection paymentSection = new PaymentSection();
        ReceiptSection receiptSection = new ReceiptSection();
        while (true) {
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Fees");
            System.out.println("4. View Fees");
            System.out.println("5. Make Payment");
            System.out.println("6. View Receipts");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    studentSection.addStudent();
                    break;
                case 2:
                    studentSection.viewStudents();
                    break;
                case 3:
                    feesSection.addFees();
                    break;
                case 4:
                    feesSection.viewFees();
                    break;
                case 5:
                    paymentSection.makePayment();
                    break;
                case 6:
                    receiptSection.viewReceipts();
                    break;
                case 7:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
