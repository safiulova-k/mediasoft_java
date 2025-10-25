@DeprecatedEx(message = "Используйте класс NewService")
public class OldService { //пример устаревшего класса

    @DeprecatedEx(message = "Вызовите newCompute()")
    public int compute(int x) { // пример устаревшего метода
        return x * 2;
    }

    public int newCompute(int x) {
        return x * 3;
    }

    @DeprecatedEx(message = "Используйте метод newAction()")
    private void oldAction() { // еще один пример устаревшего метода
        // что-то устаревшее
    }
}
