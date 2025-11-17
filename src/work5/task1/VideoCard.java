package work5.task1;

/**
 *
 * Клас VideoCard - Конкретний елемент (ConcreteElement), частина структури комп'ютера
 * @author Журавель Богдана ІО-42
 */
public class VideoCard implements ComputerPart {
    // Внутрішній стан
    private final double powerConsumption = 250.0; // Вт

    /**
     * Реалізація методу accept() з інтерфейсу ComputerPart.
     * Делегує виконання операції конкретному методу відвідувача.
     * @param visitor об'єкт-відвідувач.
     */
    @Override
    public void accept(ComputerPartVisitor visitor) {
        // Викликаємо відповідний метод visit() для цього конкретного елемента
        System.out.println("Елемент VideoCard викликав visitor.visit(this)");
        visitor.visit(this);
    }

    public double getPowerConsumption() {
        return powerConsumption;
    }
}