import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        FoodOrderDAO dao = new FoodOrderDAO();
        Scanner sc = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("    Welcome to Online Food Order System");
        System.out.println("========================================");

        boolean running = true;

        while (running) {
            System.out.println("\n---------- MAIN MENU ----------");
            System.out.println("1. Show Menu");
            System.out.println("2. Place Order");
            System.out.println("3. View All Orders");
            System.out.println("4. Calculate Total Bill");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    dao.showMenu();
                    break;

                case 2:
                    dao.showMenu();
                    System.out.print("\nEnter Menu Item ID to order: ");
                    int itemId = sc.nextInt();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    dao.placeOrder(itemId, qty);
                    break;

                case 3:
                    dao.viewAllOrders();
                    break;

                case 4:
                    dao.calculateBill();
                    break;

                case 5:
                    System.out.println("Thank you for ordering! Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice! Please enter 1-5.");
            }
        }

        sc.close();
    }
}
