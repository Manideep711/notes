class User {
    private String name;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class OrderService {
    private String orderName;

    public void setOrderName(String orderName) {
        this.orderName = orderName;
    }

    public String getOrderName() {
        return orderName;
    }
}

class PaymentService{
    private String paymentType;
    public void setPaymentType(String paymentType){
        this.paymentType=paymentType;
    }
    public String getPaymentType(){
        return paymentType;
    }
}
class AppService {
    User user;
    OrderService orderService;
    PaymentService paymentService;
    AppService(User user, OrderService orderService,PaymentService paymentService) {
        this.user = user;
        this.orderService = orderService;
        this.paymentService=paymentService;
    }

    public void printDetails() {
        System.out.println("User: " + user.getName() + " | Order: " + orderService.getOrderName()+" | payment Type: "+paymentService.getPaymentType());
    }
}

class Container {
    public static AppService getDetails() {
        User user = new User();
        user.setName("Manideep");

        OrderService orderService = new OrderService();
        orderService.setOrderName("Pizza");
         PaymentService paymentService=new PaymentService();
         paymentService.setPaymentType("UPI");
        AppService appService = new AppService(user, orderService,paymentService);
        return appService;
    }
}

public class Main {
    public static void main(String[] args) {
        AppService appService = Container.getDetails();
        appService.printDetails();
    }
}