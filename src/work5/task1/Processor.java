package work5.task1;

/**
 ** Клас Processor - Конкретний елемент (ConcreteElement), частина структури комп'ютера
 * @author Журавель Богдана ІО-42
 */
public class Processor implements ComputerPart {
    // Внутрішній стан
    private final double powerConsumption = 85.0; //Вт

    @Override
    public void accept(ComputerPartVisitor visitor) {
        // Делегує обробку конкретному методу відвідувача
        System.out.println("Елемент Processor викликав visitor.visit(this)");
        visitor.visit(this);
    }

    public double getPowerConsumption() {
        return powerConsumption;
    }
}