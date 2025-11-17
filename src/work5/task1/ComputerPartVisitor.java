package work5.task1;

/**
 * Visitor (Відвідувач) - інтерфейс, який визначає набір методів visit() для кожного типу елемента
 * Це дозволяє виконувати додаткові операції без зміни коду класів компонентів
 * @author Журавель Богдана ІО-42
 */
public interface ComputerPartVisitor {
    void visit(Processor processor);
    void visit(Memory memory);
    void visit(VideoCard videoCard);
    void visit(Computer computer);
}