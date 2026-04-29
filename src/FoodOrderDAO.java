import java.sql.*;

public class FoodOrderDAO {

    // ==================== SHOW MENU ====================
    public void showMenu() {
        String sql = "SELECT * FROM menu";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n-------- FOOD MENU --------");
            System.out.printf("%-5s %-25s %-10s%n", "ID", "Item Name", "Price (Rs)");
            System.out.println("------------------------------------------");

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("%-5d %-25s %-10.2f%n",
                        rs.getInt("id"),
                        rs.getString("item_name"),
                        rs.getDouble("price"));
            }
            if (!found) System.out.println("Menu is empty!");

        } catch (SQLException e) {
            System.out.println("Error loading menu: " + e.getMessage());
        }
    }

    // ==================== PLACE ORDER ====================
    public void placeOrder(int menuItemId, int quantity) {
        // First get item name and price from menu
        String menuSql = "SELECT item_name, price FROM menu WHERE id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement menuPs = con.prepareStatement(menuSql)) {

            menuPs.setInt(1, menuItemId);
            ResultSet rs = menuPs.executeQuery();

            if (!rs.next()) {
                System.out.println("Invalid menu item ID!");
                return;
            }

            String itemName  = rs.getString("item_name");
            double price     = rs.getDouble("price");
            double totalPrice = price * quantity;

            // Insert into orders table
            String orderSql = "INSERT INTO orders (item_name, quantity, total_price) VALUES (?, ?, ?)";
            PreparedStatement orderPs = con.prepareStatement(orderSql);
            orderPs.setString(1, itemName);
            orderPs.setInt(2, quantity);
            orderPs.setDouble(3, totalPrice);
            orderPs.executeUpdate();

            System.out.println("\n--- Order Placed! ---");
            System.out.println("Item     : " + itemName);
            System.out.println("Quantity : " + quantity);
            System.out.printf("Total    : Rs %.2f%n", totalPrice);

        } catch (SQLException e) {
            System.out.println("Error placing order: " + e.getMessage());
        }
    }

    // ==================== VIEW ALL ORDERS ====================
    public void viewAllOrders() {
        String sql = "SELECT * FROM orders";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n-------- ORDER HISTORY --------");
            System.out.printf("%-10s %-25s %-10s %-12s%n",
                    "Order ID", "Item Name", "Quantity", "Total (Rs)");
            System.out.println("-------------------------------------------------------");

            boolean found = false;
            double grandTotal = 0;

            while (rs.next()) {
                found = true;
                double total = rs.getDouble("total_price");
                grandTotal += total;
                System.out.printf("%-10d %-25s %-10d %-12.2f%n",
                        rs.getInt("order_id"),
                        rs.getString("item_name"),
                        rs.getInt("quantity"),
                        total);
            }

            if (!found) {
                System.out.println("No orders placed yet.");
            } else {
                System.out.println("-------------------------------------------------------");
                System.out.printf("%-47s Rs %.2f%n", "GRAND TOTAL:", grandTotal);
            }

        } catch (SQLException e) {
            System.out.println("Error fetching orders: " + e.getMessage());
        }
    }

    // ==================== CALCULATE TOTAL BILL ====================
    public void calculateBill() {
        String sql = "SELECT SUM(total_price) AS grand_total FROM orders";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                double grandTotal = rs.getDouble("grand_total");
                System.out.printf("%nTotal Bill Amount: Rs %.2f%n", grandTotal);
            }

        } catch (SQLException e) {
            System.out.println("Error calculating bill: " + e.getMessage());
        }
    }
}
