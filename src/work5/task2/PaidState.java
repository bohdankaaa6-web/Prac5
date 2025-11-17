package work5.task2;

/**
 * Клас PaidState - Конкретний стан: Оплачене замовлення.
 * Дозволені переходи: {@code ship}, {@code cancel}.
 *  @author Журавель Богдана ІО-42
 */
public class PaidState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("-> Помилка: Замовлення №" + order.getOrderId() + " вже оплачене.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("-> Успіх: Замовлення №" + order.getOrderId() + " відправлено.");
        // Перехід до ShippedState
        order.setState(new ShippedState());
    }

    @Override
    public void deliver(Order order) {
        System.out.println("-> Помилка: Замовлення №" + order.getOrderId() + " не можна доставити, поки воно не відправлене.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("-> Успіх: Замовлення №" + order.getOrderId() + " скасовано після оплати (потрібне повернення коштів).");
        // Перехід до CancelledState
        order.setState(new CancelledState());
    }

    @Override
    public String getStatus() {
        return "Paid";
    }
}