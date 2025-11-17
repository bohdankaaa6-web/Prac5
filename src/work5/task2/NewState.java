package work5.task2;

/**
 * Клас NewState - Конкретний стан: Нове замовлення.
 * Дозволені переходи: {@code pay}, {@code cancel}
 * @author Журавель Богдана ІО-42
 */
public class NewState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("-> Успіх: Замовлення №" + order.getOrderId() + " оплачено.");
        // Перехід до PaidState
        order.setState(new PaidState());
    }

    @Override
    public void ship(Order order) {
        System.out.println("-> Помилка: Замовлення №" + order.getOrderId() + " не можна відправити, поки воно не оплачене.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("-> Помилка: Замовлення №" + order.getOrderId() + " не можна доставити, поки воно не оплачене.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("-> Успіх: Замовлення №" + order.getOrderId() + " скасовано до оплати.");
        // Перехід до CancelledState
        order.setState(new CancelledState());
    }

    @Override
    public String getStatus() {
        return "New";
    }
}
