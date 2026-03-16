package BaiTap2;

// Interface định nghĩa chiến lược giảm giá
// Tất cả các loại giảm giá đều phải implement interface này
interface DiscountStrategy {

    // Phương thức áp dụng giảm giá
    double applyDiscount(double totalAmount);
}


// Giảm giá theo phần trăm (ví dụ 10%, 20%)
class PercentageDiscount implements DiscountStrategy {

    private double percent; // phần trăm giảm giá

    // constructor nhận % giảm
    public PercentageDiscount(double percent) {
        this.percent = percent;
    }

    // tính tiền sau khi giảm
    public double applyDiscount(double totalAmount) {
        return totalAmount - (totalAmount * percent / 100);
    }
}


// Giảm giá theo số tiền cố định (ví dụ giảm 50.000)
class FixedDiscount implements DiscountStrategy {

    private double amount; // số tiền giảm

    public FixedDiscount(double amount) {
        this.amount = amount;
    }

    public double applyDiscount(double totalAmount) {
        return totalAmount - amount;
    }
}


// Không áp dụng giảm giá
class NoDiscount implements DiscountStrategy {

    public double applyDiscount(double totalAmount) {
        return totalAmount; // trả về nguyên giá
    }
}


// Loại giảm giá mới (HolidayDiscount)
// Ví dụ giảm 15% vào ngày lễ
// Quan trọng: thêm class mới mà KHÔNG sửa code cũ → đúng nguyên lý OCP
class HolidayDiscount implements DiscountStrategy {

    public double applyDiscount(double totalAmount) {
        return totalAmount - (totalAmount * 15 / 100);
    }
}


// Class dùng để tính tiền đơn hàng sau khi áp dụng chiến lược giảm giá
class DiscountCalculator {

    // biến lưu chiến lược giảm giá
    private DiscountStrategy discountStrategy;

    // constructor nhận chiến lược giảm giá
    public DiscountCalculator(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    // tính tiền sau khi giảm
    public double calculate(double totalAmount) {
        return discountStrategy.applyDiscount(totalAmount);
    }
}


// Class chính để chạy chương trình
public class BaiTap2 {

    public static void main(String[] args) {

        // Tổng tiền đơn hàng
        double total = 1000000;


        // Áp dụng giảm giá 10%
        DiscountCalculator order1 =
                new DiscountCalculator(new PercentageDiscount(10));

        System.out.println("Đơn hàng: tổng tiền 1.000.000, áp dụng PercentageDiscount 10%");
        System.out.println("Số tiền sau giảm: " + order1.calculate(total));


        // Áp dụng giảm giá cố định 50.000
        DiscountCalculator order2 =
                new DiscountCalculator(new FixedDiscount(50000));

        System.out.println("\nĐơn hàng: tổng tiền 1.000.000, áp dụng FixedDiscount 50.000");
        System.out.println("Số tiền sau giảm: " + order2.calculate(total));


        // Không giảm giá
        DiscountCalculator order3 =
                new DiscountCalculator(new NoDiscount());

        System.out.println("\nĐơn hàng: tổng tiền 1.000.000, áp dụng NoDiscount");
        System.out.println("Số tiền sau giảm: " + order3.calculate(total));


        // Giảm giá ngày lễ 15% (class mới)
        DiscountCalculator order4 =
                new DiscountCalculator(new HolidayDiscount());

        System.out.println("\nThêm HolidayDiscount 15%");
        System.out.println("Số tiền sau giảm: " + order4.calculate(total));
    }
}