package work5.task1;
/**
 * Клас Memory - Конкретний елемент (ConcreteElement), частина структури комп'ютера
 * @author Журавель Богдана ІО-42
 */
public class Memory implements ComputerPart {
    // Внутрішній стан
    private final double powerConsumption = 10.0;

    @Override
    public void accept(ComputerPartVisitor visitor) {
        System.out.println("Елемент Memory викликав visitor.visit(this)");
        visitor.visit(this);
    }

    public double getPowerConsumption() {
        return powerConsumption;
    }
}