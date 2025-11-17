package work5.task2;

/**
 * Клас CancelledState - Конкретний стан: Скасоване замовлення.
 * Це кінцевий стан. Переходи неможливі.
 * @author Журавель Богдана ІО-42
 */
public class CancelledState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("-> Помилка: Замовлення №" + order.getOrderId() + " скасовано і не може бути оплачене.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("-> Помилка: Замовлення №" + order.getOrderId() + " скасовано і не може бути відправлене.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("-> Помилка: Замовлення №" + order.getOrderId() + " скасовано і не може бути доставлене.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("-> Помилка: Замовлення №" + order.getOrderId() + " вже скасовано.");
    }

    @Override
    public String getStatus() {
        return "Cancelled";
    }
}
