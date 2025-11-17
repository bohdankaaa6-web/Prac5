package work5.task1;
/**
 * @author Журавель Богдана ІО-42
 */

/**
 * PowerCalculatorVisitor - Concrete Visitor, який реалізує конкретну дію - обчислення загальної потужності.
 */
public class PowerCalculatorVisitor implements ComputerPartVisitor {
    private double totalPower = 0.0;

    @Override
    public void visit(Processor processor) {
        totalPower += processor.getPowerConsumption();
        System.out.println("Підрахунок потужності Processor. Потужність: " + processor.getPowerConsumption() + " Вт.");
    }

    @Override
    public void visit(Memory memory) {
        totalPower += memory.getPowerConsumption();
        System.out.println("Підрахунок потужності Memory. Потужність: " + memory.getPowerConsumption() + " Вт.");
    }

    @Override
    public void visit(VideoCard videoCard) {
        totalPower += videoCard.getPowerConsumption();
        System.out.println("Підрахунок потужності VideoCard. Потужність: " + videoCard.getPowerConsumption() + " Вт.");
    }

    @Override
    public void visit(Computer computer) {
        // Додаємо базове споживання самого корпусу/системи
        totalPower += computer.getBasePowerConsumption();
        System.out.println("Підрахунок базової потужності Computer. Потужність: " + computer.getBasePowerConsumption() + " Вт.");
        // Обхід дочірніх елементів відбувається в класі Computer (Computer.accept())
    }

    public double getTotalPower() {
        return totalPower;
    }
}