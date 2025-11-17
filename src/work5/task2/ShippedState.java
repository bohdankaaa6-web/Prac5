package work5.task2;

/**
 * Клас ShippedState - Конкретний стан: Відправлене замовлення.
 * Дозволені переходи: {@code deliver}.
 * @author Журавель Богдана ІО-42
 */
public class ShippedState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("-> Помилка: Замовлення №" + order.getOrderId() + " вже оплачене та відправлене.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("-> Помилка: Замовлення №" + order.getOrderId() + " вже відправлене.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("-> Успіх: Замовлення №" + order.getOrderId() + " доставлено клієнту.");
        // Перехід до DeliveredState
        order.setState(new DeliveredState());
    }

    @Override
    public void cancel(Order order) {
        System.out.println("-> Помилка: Замовлення №" + order.getOrderId() + " вже в дорозі. Скасування неможливе.");
    }

    @Override
    public String getStatus() {
        return "Shipped";
    }
}
