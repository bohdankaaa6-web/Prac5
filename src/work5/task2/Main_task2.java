package work5.task2;

/**
 * Клас Main_task2 - Клієнтський клас для демонстрації шаблону State.
 * Створює об'єкт Context (Order) і викликає на ньому дії, щоб продемонструвати динамічну зміну поведінки.
 * @author Журавель Богдана ІО-42
 */
public class Main_task2 {
    /**
     * Точка входу в програму.
     * @param args аргументи командного рядка (не використовуються).
     */
    public static void main(String[] args) {
        Order order1 = new Order(101); // New State

        System.out.println("\n Тестування успішного життєвого циклу замовлення №101 ");

        // 1. New -> Paid
        order1.pay();
        // Спроба недійсного переходу
        order1.deliver();

        // 2. Paid -> Shipped
        order1.ship();
        // Спроба недійсного переходу
        order1.pay();

        // 3. Shipped -> Delivered
        order1.deliver();
        // Спроба недійсного переходу
        order1.cancel();


        System.out.println("\n Тестування скасування замовлення №102 ");
        Order order2 = new Order(102);

        // 1. New -> Cancelled
        order2.cancel();
        // Спроба дій після скасування
        order2.pay();
        order2.ship();
    }
}
