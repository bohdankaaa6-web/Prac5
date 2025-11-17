package work5.task1;
/**
 * Клас Computer - Складений елемент (Composite/ObjectStructure) у шаблоні Visitor
 * @author Журавель Богдана ІО-42
 */

import java.util.ArrayList;
import java.util.List;

public class Computer implements ComputerPart {
    private List<ComputerPart> parts = new ArrayList<>();
    private final double basePowerConsumption = 20.0; // Вт (корпус, вентилятори, тощо)

    public void addPart(ComputerPart part) {
        System.out.println("Метод addPart: додано компонент до Computer");
        parts.add(part);
    }

    @Override
    public void accept(ComputerPartVisitor visitor) {
        // 1. Обробка самого компонента
        System.out.println("Елемент Computer викликав visitor.visit(this)");
        visitor.visit(this);

        // 2. Обхід дочірніх елементів (рекурсія)
        for (ComputerPart part : parts) {
            part.accept(visitor);
        }
    }

    public List<ComputerPart> getParts() {
        return parts;
    }

    public double getBasePowerConsumption() {
        return basePowerConsumption;
    }
}