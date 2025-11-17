package work5.task1;
/**
 * Клас Main_task1 - Клієнтський клас для демонстрації шаблону Visitor.
 * Створює структуру об'єктів (комп'ютер) і застосовує до неї різних відвідувачів (операції)
 *
 * @author Журавель Богдана ІО-42
 */
public class Main_task1 {
    public static void main(String[] args) {
        // 1. Створення ієрархічної структури комп'ютера
        Computer gamingPC = new Computer();
        gamingPC.addPart(new Processor());
        gamingPC.addPart(new Memory());
        gamingPC.addPart(new VideoCard());

        // Вкладений компонент (наприклад, підсистема)
        Computer officePC = new Computer();
        officePC.addPart(new Processor());
        officePC.addPart(new Memory());

        gamingPC.addPart(officePC);

        // 2. Застосування операції визначення загальної потужності
        System.out.println("\n Застосування: PowerCalculatorVisitor ");
        PowerCalculatorVisitor powerVisitor = new PowerCalculatorVisitor();
        gamingPC.accept(powerVisitor);

        System.out.printf("\n Загальна потужність комп'ютера: %.2f Вт\n", powerVisitor.getTotalPower());

        // 3. Можливість додати новий тип операцій (наприклад, Display) без зміни коду компонентів
        System.out.println("\n Додавання нової операції: DisplayVisitor ");
        ComputerPartVisitor displayVisitor = new DisplayVisitor();
        gamingPC.accept(displayVisitor);
    }
}

// 4. Реалізація нової операції (DisplayVisitor)
class DisplayVisitor implements ComputerPartVisitor {
    @Override
    public void visit(Processor processor) {
        System.out.println("Відображення: Процесор");
    }

    @Override
    public void visit(Memory memory) {
        System.out.println("Відображення: Пам'ять");
    }

    @Override
    public void visit(VideoCard videoCard) {
        System.out.println("Відображення: Відеокарта");
    }

    @Override
    public void visit(Computer computer) {
        System.out.println("Відображення: Комп'ютер/Корпус");
    }
}