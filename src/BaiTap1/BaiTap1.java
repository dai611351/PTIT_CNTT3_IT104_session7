package BaiTap1;

import java.util.*;

// BaiTap1.Product
class Product {
    String id;
    String name;
    double price;

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

// BaiTap1.Customer
class Customer {
    String name;
    String email;
    String address;

    public Customer(String name, String email, String address) {
        this.name = name;
        this.email = email;
        this.address = address;
    }
}

// BaiTap1.Order
class Order {
    String orderId;
    Customer customer;
    Map<Product, Integer> items;
    double total;

    public Order(String orderId, Customer customer, Map<Product, Integer> items) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = items;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}

// BaiTap1.OrderCalculator
class OrderCalculator {
    public double calculateTotal(Order order) {
        double total = 0;

        for (Map.Entry<Product, Integer> entry : order.items.entrySet()) {
            Product product = entry.getKey();
            int quantity = entry.getValue();
            total += product.price * quantity;
        }

        return total;
    }
}

// BaiTap1.OrderRepository
class OrderRepository {
    List<Order> orders = new ArrayList<>();

    public void save(Order order) {
        orders.add(order);
        System.out.println("Đã lưu đơn hàng " + order.orderId);
    }
}

// BaiTap1.EmailService
class EmailService {
    public void sendEmail(Customer customer, String message) {
        System.out.println("Đã gửi email đến " + customer.email + ": " + message);
    }
}

public class BaiTap1 {

    public static void main(String[] args) {

        // Tạo sản phẩm
        Product p1 = new Product("SP01", "Laptop", 15000000);
        Product p2 = new Product("SP02", "Chuột", 300000);

        System.out.println("Tạo sản phẩm: SP01 - Laptop - 15000000, SP02 - Chuột - 300000");
        System.out.println("Đã thêm sản phẩm SP01, SP02");

        // Tạo khách hàng
        Customer customer = new Customer("Nguyễn Văn A", "a@example.com", "Hà Nội");

        System.out.println("Tạo khách hàng: Nguyễn Văn A - a@example.com");
        System.out.println("Đã thêm khách hàng");

        // Tạo danh sách sản phẩm trong đơn
        Map<Product, Integer> items = new HashMap<>();
        items.put(p1, 1);
        items.put(p2, 2);

        // Tạo đơn hàng
        Order order = new Order("ORD001", customer, items);

        System.out.println("Tạo đơn hàng: SP01 (1 cái), SP02 (2 cái)");
        System.out.println("Đơn hàng ORD001 được tạo");

        // Tính tổng tiền
        OrderCalculator calculator = new OrderCalculator();
        double total = calculator.calculateTotal(order);
        order.setTotal(total);

        System.out.println("Tính tổng tiền");
        System.out.println("Tổng tiền: " + total);

        // Lưu đơn hàng
        OrderRepository repository = new OrderRepository();
        repository.save(order);

        // Gửi email
        EmailService emailService = new EmailService();
        emailService.sendEmail(customer, "Đơn hàng " + order.orderId + " đã được tạo");
    }
}