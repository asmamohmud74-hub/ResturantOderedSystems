    import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

    class Order {
        int orderID;
        String customerName;
        String foodName;
        double price;

        Order(int orderID, String customerName,
              String foodName, double price) {

            this.orderID = orderID;
            this.customerName = customerName;
            this.foodName = foodName;
            this.price = price;
        }

        void displayOrder() {
            System.out.println("Order ID: " + orderID);
            System.out.println("Customer: " + customerName);
            System.out.println("Food: " + foodName);
            System.out.println("Price: $" + price);
            System.out.println("-------------------------");
        }
    }

    public class RestaurantOrderSystem {

        static Queue<Order> orders = new LinkedList<>();
        static Scanner input = new Scanner(System.in);

        // Add New Order
        static void addOrder() {

            System.out.print("Enter Order ID: ");
            int id = input.nextInt();
            input.nextLine();

            System.out.print("Enter Customer Name: ");
            String customer = input.nextLine();

            System.out.print("Enter Food Name: ");
            String food = input.nextLine();

            System.out.print("Enter Price: ");
            double price = input.nextDouble();

            Order order = new Order(id, customer, food, price);

            orders.offer(order);

            System.out.println("Order Added Successfully!");
        }

        // Display All Orders
        static void displayAllOrders() {

            if (orders.isEmpty()) {
                System.out.println("Queue is Empty!");
                return;
            }

            for (Order order : orders) {
                order.displayOrder();
            }
        }

        // Display First Order
        static void displayFirstOrder() {

            Order first = orders.peek();

            if (first == null) {
                System.out.println("No Orders Available!");
            } else {
                System.out.println("First Order:");
                first.displayOrder();
            }
        }

        // Display Last Order
        static void displayLastOrder() {

            if (orders.isEmpty()) {
                System.out.println("No Orders Available!");
                return;
            }

            Order last = ((LinkedList<Order>) orders).getLast();

            System.out.println("Last Order:");
            last.displayOrder();
        }

        // Process Next Order
        static void processNextOrder() {

            Order processed = orders.poll();

            if (processed == null) {
                System.out.println("No Orders to Process!");
            } else {
                System.out.println("Order Processed:");
                processed.displayOrder();
            }
        }

        // Search Order
        static void searchOrder() {

            System.out.print("Enter Order ID: ");
            int id = input.nextInt();

            for (Order order : orders) {

                if (order.orderID == id) {
                    System.out.println("Order Found!");
                    order.displayOrder();
                    return;
                }
            }

            System.out.println("Order Not Found!");
        }

        // Cancel Pending Order
        static void cancelOrder() {

            System.out.print("Enter Order ID: ");
            int id = input.nextInt();

            boolean removed = orders.removeIf(
                    order -> order.orderID == id
            );

            if (removed) {
                System.out.println("Order Cancelled!");
            } else {
                System.out.println("Order Not Found!");
            }
        }

        // Remaining Orders
        static void remainingOrders() {
            System.out.println("Remaining Orders: " + orders.size());
        }

        // Clear All Orders
        static void clearOrders() {
            orders.clear();
            System.out.println("All Orders Cleared!");
        }

        // Main Method
        public static void main(String[] args) {

            int choice;

            do {
                System.out.println("\n===== RESTAURANT ORDER SYSTEM =====");
                System.out.println("1. Add New Order");
                System.out.println("2. Display All Orders");
                System.out.println("3. Display First Order");
                System.out.println("4. Display Last Order");
                System.out.println("5. Process Next Order");
                System.out.println("6. Search Order");
                System.out.println("7. Cancel Order");
                System.out.println("8. Remaining Orders");
                System.out.println("9. Clear All Orders");
                System.out.println("0. Exit");

                System.out.print("Enter Choice: ");
                choice = input.nextInt();

                switch (choice) {

                    case 1:
                        addOrder();
                        break;

                    case 2:
                        displayAllOrders();
                        break;

                    case 3:
                        displayFirstOrder();
                        break;

                    case 4:
                        displayLastOrder();
                        break;

                    case 5:
                        processNextOrder();
                        break;

                    case 6:
                        searchOrder();
                        break;

                    case 7:
                        cancelOrder();
                        break;

                    case 8:
                        remainingOrders();
                        break;

                    case 9:
                        clearOrders();
                        break;

                    case 0:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 0);
        }
    }

