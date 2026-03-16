package BaiTap3;

// Interface chung cho tất cả phương thức thanh toán
interface PaymentMethod {

    // phương thức thanh toán chung
    void pay(double amount);
}


// Interface thanh toán COD
// chỉ chứa chức năng dành cho COD
interface CODPayable extends PaymentMethod {

    void processCOD(double amount);
}


// Interface thanh toán bằng thẻ
interface CardPayable extends PaymentMethod {

    void processCreditCard(double amount);
}


// Interface thanh toán ví điện tử
interface EWalletPayable extends PaymentMethod {

    void processEWallet(double amount);
}


// Thanh toán COD
class CODPayment implements CODPayable {

    public void processCOD(double amount) {
        System.out.println("Xử lý thanh toán COD: " + amount + " - Thành công");
    }

    // implement phương thức chung
    public void pay(double amount) {
        processCOD(amount);
    }
}


// Thanh toán thẻ tín dụng
class CreditCardPayment implements CardPayable {

    public void processCreditCard(double amount) {
        System.out.println("Xử lý thanh toán thẻ tín dụng: " + amount + " - Thành công");
    }

    public void pay(double amount) {
        processCreditCard(amount);
    }
}


// Thanh toán MoMo (ví điện tử)
class MomoPayment implements EWalletPayable {

    public void processEWallet(double amount) {
        System.out.println("Xử lý thanh toán MoMo: " + amount + " - Thành công");
    }

    public void pay(double amount) {
        processEWallet(amount);
    }
}


// Class xử lý thanh toán
// nhận interface chung PaymentMethod
// nên có thể nhận mọi loại thanh toán
class PaymentProcessor {

    private PaymentMethod paymentMethod;

    public PaymentProcessor(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void process(double amount) {
        paymentMethod.pay(amount);
    }
}


// Class chạy chương trình
public class BaiTap3 {

    public static void main(String[] args) {

        // Thanh toán COD
        PaymentProcessor cod =
                new PaymentProcessor(new CODPayment());

        cod.process(500000);


        // Thanh toán thẻ tín dụng
        PaymentProcessor card =
                new PaymentProcessor(new CreditCardPayment());

        card.process(1000000);


        // Thanh toán MoMo
        PaymentProcessor momo =
                new PaymentProcessor(new MomoPayment());

        momo.process(750000);


        System.out.println("\nKiểm tra LSP:");

        // thay thế implementation
        PaymentMethod payment = new CreditCardPayment();
        payment.pay(1000000);

        // thay thế bằng MoMo nhưng chương trình vẫn chạy
        payment = new MomoPayment();
        payment.pay(750000);
    }
}