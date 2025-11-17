package work5.task2;

/**
 * Клас DeliveredState - Конкретний стан: Доставлене замовлення.
 * Це кінцевий стан. Переходи неможливі.
 * @author Журавель Богдана ІО-42
 */
public class DeliveredState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("-> Помилка: Замовлення №" + order.getOrderId() + " вже виконано і доставлено.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("-> Помилка: Замовлення №" + order.getOrderId() + " вже виконано і доставлено.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("-> Помилка: Замовлення №" + order.getOrderId() + " вже доставлено.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("-> Помилка: Замовлення №" + order.getOrderId() + " не можна скасувати після доставки.");
    }

    @Override
    public String getStatus() {
        return "Delivered";
    }
}
