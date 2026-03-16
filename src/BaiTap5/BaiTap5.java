package BaiTap5;

import java.util.*;

// =======================
// MODEL
// =======================

class Product {
    String id;
    String name;
    double price;
    String category;

    public Product(String id, String name, double price, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }
}

class Customer {
    String name;
    String email;
    String phone;

    public Customer(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
}

class OrderItem {
    Product product;
    int quantity;

    public OrderItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double getTotal() {
        return product.price * quantity;
    }
}

class Order {
    String id;
    Customer customer;
    List<OrderItem> items = new ArrayList<>();
    double total;
    double finalAmount;

    public Order(String id, Customer customer) {
        this.id = id;
        this.customer = customer;
    }
}

// =======================
// DISCOUNT STRATEGY (OCP)
// =======================

interface DiscountStrategy {
    double applyDiscount(double amount);
}

class PercentageDiscount implements DiscountStrategy {

    double percent;

    public PercentageDiscount(double percent) {
        this.percent = percent;
    }

    public double applyDiscount(double amount) {
        return amount - (amount * percent / 100);
    }
}

class FixedDiscount implements DiscountStrategy {

    double value;

    public FixedDiscount(double value) {
        this.value = value;
    }

    public double applyDiscount(double amount) {
        return amount - value;
    }
}

class HolidayDiscount implements DiscountStrategy {

    public double applyDiscount(double amount) {
        return amount * 0.85;
    }
}

// =======================
// PAYMENT METHOD (LSP)
// =======================

interface PaymentMethod {
    void pay(double amount);
}

class CODPayment implements PaymentMethod {

    public void pay(double amount) {
        System.out.println("Thanh toán COD: " + amount);
    }
}

class CreditCardPayment implements PaymentMethod {

    public void pay(double amount) {
        System.out.println("Thanh toán thẻ tín dụng: " + amount);
    }
}

class MomoPayment implements PaymentMethod {

    public void pay(double amount) {
        System.out.println("Thanh toán MoMo: " + amount);
    }
}

class VNPayPayment implements PaymentMethod {

    public void pay(double amount) {
        System.out.println("Thanh toán VNPay: " + amount);
    }
}

// =======================
// REPOSITORY (DIP)
// =======================

interface OrderRepository {
    void save(Order order);
    List<Order> findAll();
}

class FileOrderRepository implements OrderRepository {

    List<Order> orders = new ArrayList<>();

    public void save(Order order) {
        orders.add(order);
        System.out.println("Đã lưu đơn hàng " + order.id);
    }

    public List<Order> findAll() {
        return orders;
    }
}

class DatabaseOrderRepository implements OrderRepository {

    List<Order> orders = new ArrayList<>();

    public void save(Order order) {
        orders.add(order);
        System.out.println("Lưu vào database: " + order.id);
    }

    public List<Order> findAll() {
        return orders;
    }
}

// =======================
// NOTIFICATION
// =======================

interface NotificationService {
    void send(String message);
}

class EmailNotification implements NotificationService {

    public void send(String message) {
        System.out.println("Đã gửi email: " + message);
    }
}

class SMSNotification implements NotificationService {

    public void send(String message) {
        System.out.println("Đã gửi SMS: " + message);
    }
}

// =======================
// INVOICE GENERATOR (SRP)
// =======================

class InvoiceGenerator {

    public void printInvoice(Order order) {

        System.out.println("\n=== HÓA ĐƠN ===");
        System.out.println("Khách: " + order.customer.name);

        for (OrderItem item : order.items) {

            System.out.println(
                    item.product.name +
                            " - SL: " + item.quantity +
                            " - Giá: " + item.product.price +
                            " - Thành tiền: " + item.getTotal()
            );
        }

        System.out.println("Tổng tiền: " + order.total);
        System.out.println("Cần thanh toán: " + order.finalAmount);
    }
}

// =======================
// ORDER SERVICE (DIP)
// =======================

class OrderService {

    private OrderRepository repository;
    private NotificationService notificationService;

    public OrderService(OrderRepository repository,
                        NotificationService notificationService) {

        this.repository = repository;
        this.notificationService = notificationService;
    }

    public void createOrder(Order order,
                            DiscountStrategy discount,
                            PaymentMethod payment) {

        double total = 0;

        for (OrderItem item : order.items) {
            total += item.getTotal();
        }

        order.total = total;
        order.finalAmount = discount.applyDiscount(total);

        payment.pay(order.finalAmount);

        repository.save(order);

        notificationService.send("Đơn hàng " + order.id + " đã được tạo");
    }

    public List<Order> getOrders() {
        return repository.findAll();
    }
}

// =======================
// MAIN MENU
// =======================

public class BaiTap5 {

    static Scanner sc = new Scanner(System.in);

    static List<Product> products = new ArrayList<>();
    static List<Customer> customers = new ArrayList<>();

    static OrderService orderService =
            new OrderService(new FileOrderRepository(),
                    new EmailNotification());

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n==== MENU ====");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Thêm khách hàng");
            System.out.println("3. Tạo đơn hàng");
            System.out.println("4. Xem đơn hàng");
            System.out.println("5. Tính doanh thu");
            System.out.println("0. Thoát");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1 -> addProduct();
                case 2 -> addCustomer();
                case 3 -> createOrder();
                case 4 -> viewOrders();
                case 5 -> revenue();
                case 0 -> System.exit(0);
            }
        }
    }

    static void addProduct() {

        System.out.print("Mã: ");
        String id = sc.nextLine();

        System.out.print("Tên: ");
        String name = sc.nextLine();

        System.out.print("Giá: ");
        double price = sc.nextDouble();
        sc.nextLine();

        System.out.print("Danh mục: ");
        String category = sc.nextLine();

        products.add(new Product(id, name, price, category));

        System.out.println("Đã thêm sản phẩm " + id);
    }

    static void addCustomer() {

        System.out.print("Tên: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("ĐT: ");
        String phone = sc.nextLine();

        customers.add(new Customer(name, email, phone));

        System.out.println("Đã thêm khách hàng");
    }

    static void createOrder() {

        Customer customer = customers.get(0);

        Product product = products.get(0);

        Order order = new Order("ORD" + (int)(Math.random()*1000), customer);

        order.items.add(new OrderItem(product,1));

        DiscountStrategy discount = new PercentageDiscount(10);

        PaymentMethod payment = new CreditCardPayment();

        orderService.createOrder(order,discount,payment);

        new InvoiceGenerator().printInvoice(order);
    }

    static void viewOrders() {

        for (Order o : orderService.getOrders()) {

            System.out.println(o.id + " - " + o.customer.name + " - " + o.finalAmount);
        }
    }

    static void revenue() {

        double sum = 0;

        for (Order o : orderService.getOrders()) {
            sum += o.finalAmount;
        }

        System.out.println("Tổng doanh thu: " + sum);
    }
}