 package work5.task1;

import work5.task1.ComputerPartVisitor;

/**
 * Element (Елемент) - абстрактний клас або інтерфейс, який описує спільну поведінку всіх компонентів
 *
 *   @author Журавель Богдана ІО-42
 */
public interface ComputerPart {
    /**
     * Метод для прийому обробника, який делегує виконання дії зовнішньому об'єкту
     * @param visitor об'єкт-відвідувач (операція).
     */
    void accept(ComputerPartVisitor visitor);
}
