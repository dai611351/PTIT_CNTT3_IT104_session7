package BaiTap4;

import java.util.*;

// =======================
// Order Model
// =======================
class Order {

    String id;

    public Order(String id) {
        this.id = id;
    }
}


// =======================
// Interface OrderRepository
// abstraction cho việc lưu đơn hàng
// =======================
interface OrderRepository {

    void save(Order order);

    List<Order> findAll();
}


// =======================
// Lưu đơn hàng vào file
// =======================
class FileOrderRepository implements OrderRepository {

    List<Order> orders = new ArrayList<>();

    public void save(Order order) {
        orders.add(order);
        System.out.println("Lưu đơn hàng vào file: " + order.id);
    }

    public List<Order> findAll() {
        return orders;
    }
}


// =======================
// Lưu đơn hàng vào database
// =======================
class DatabaseOrderRepository implements OrderRepository {

    List<Order> orders = new ArrayList<>();

    public void save(Order order) {
        orders.add(order);
        System.out.println("Lưu đơn hàng vào database: " + order.id);
    }

    public List<Order> findAll() {
        return orders;
    }
}


// =======================
// Interface NotificationService
// abstraction gửi thông báo
// =======================
interface NotificationService {

    void send(String message, String recipient);
}


// =======================
// Gửi Email
// =======================
class EmailService implements NotificationService {

    public void send(String message, String recipient) {

        System.out.println("Gửi email: " + message);
    }
}


// =======================
// Gửi SMS
// =======================
class SMSNotification implements NotificationService {

    public void send(String message, String recipient) {

        System.out.println("Gửi SMS: " + message);
    }
}


// =======================
// OrderService (module cấp cao)
// KHÔNG phụ thuộc class cụ thể
// chỉ phụ thuộc interface
// =======================
class OrderService {

    private OrderRepository orderRepository;
    private NotificationService notificationService;

    // Dependency Injection qua constructor
    public OrderService(OrderRepository orderRepository,
                        NotificationService notificationService) {

        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    // tạo đơn hàng
    public void createOrder(String id) {

        Order order = new Order(id);

        orderRepository.save(order);

        notificationService.send(
                "Đơn hàng " + id + " đã được tạo",
                "customer"
        );
    }
}


// =======================
// Main chạy chương trình
// =======================
public class BaiTap4 {

    public static void main(String[] args) {

        System.out.println("Dùng FileOrderRepository và EmailService");

        OrderService service1 =
                new OrderService(
                        new FileOrderRepository(),
                        new EmailService()
                );

        service1.createOrder("ORD001");


        System.out.println("\nĐổi sang DatabaseOrderRepository và SMSNotification");

        OrderService service2 =
                new OrderService(
                        new DatabaseOrderRepository(),
                        new SMSNotification()
                );

        service2.createOrder("ORD002");
    }
}
