package work5.task2;

/**
 * Клас Order - Клас Context у шаблоні State.
 * Містить посилання на об'єкт поточного стану (OrderState) і делегує йому виконання всіх специфічних для стану дій.
 * @author Журавель Богдана ІО-42
 */
public class Order {
    private OrderState currentState;
    private final int orderId;

    /**
     * Конструктор замовлення. Ініціалізує початковий стан як NewState.
     * @param orderId Унікальний ідентифікатор замовлення.
     */
    public Order(int orderId) {
        this.orderId = orderId;
        // Початковий стан
        this.currentState = new NewState();
        System.out.println("Замовлення №" + orderId + " створено. Початковий стан: " + currentState.getStatus());
    }

    /**
     * Змінює поточний стан замовлення.
     * @param newState Новий об'єкт стану.
     */
    public void setState(OrderState newState) {
        System.out.println("Замовлення №" + orderId + ": Перехід зі стану [" + this.currentState.getStatus() +
                "] до стану [" + newState.getStatus() + "]");
        this.currentState = newState;
    }

    /**
     * Делегує дію оплати поточному об'єкту стану.
     */
    public void pay() {
        currentState.pay(this);
    }

    /**
     * Делегує дію відправки поточному об'єкту стану.
     */
    public void ship() {
        currentState.ship(this);
    }

    /**
     * Делегує дію доставки поточному об'єкту стану.
     */
    public void deliver() {
        currentState.deliver(this);
    }

    /**
     * Делегує дію скасування поточному об'єкту стану.
     */
    public void cancel() {
        currentState.cancel(this);
    }

    /**
     * Повертає поточний стан замовлення.
     * @return Об'єкт поточного стану.
     */
    public OrderState getCurrentState() {
        return currentState;
    }

    /**
     * Повертає ID замовлення.
     * @return ID замовлення.
     */
    public int getOrderId() {
        return orderId;
    }
}
