import java.util.function.Predicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1. Работа с лямбда-выражениями");
        System.out.println("Задание 1.1. Лямбда выражение для интерфейса Printable");
        Printable printable = () -> System.out.println("Печатает!");
        printable.print();

        System.out.println("\nЗадание 1.2. Проверка пустой строки");
        //  true, если строка не null
        Predicate<String> notNull = s -> s != null;
        // true, если строка не пуста
        Predicate<String> notEmpty = s -> !s.isEmpty();
        // строка не null и не пуста
        Predicate<String> notNullAndNotEmpty = notNull.and(notEmpty);

        String test1 = null;
        String test2 = "";
        String test3 = "test";

        System.out.println("test1 (null): " + notNullAndNotEmpty.test(test1)); // false, потому что строка null
        System.out.println("test2 (\"\"): " + notNullAndNotEmpty.test(test2)); // false, потому что строка пуста
        System.out.println("test3 (\"test\"): " + notNullAndNotEmpty.test(test3)); // true, потому что строка не null и не пуста

        System.out.println("\nЗадание 1.3. Проверка строки(проверяет, что строка начинается буквой “J”или “N” и заканчивается “A”)");
        Predicate<String> checkString =
                s -> (s.startsWith("J") || s.startsWith("N")) && s.endsWith("A");

        String str1 = "JOKE";
        String str2 = "JAVA";
        String str3 = "NIGHT";
        String str4 = "NINJA";
        String str5 = "IDEA";

        System.out.println(str1 + " → " + checkString.test(str1)); // false, потому что заканчивается не на A
        System.out.println(str2 + " → " + checkString.test(str2)); // true
        System.out.println(str3 + " → " + checkString.test(str3)); // false, потому что заканчивается не на A
        System.out.println(str4 + " → " + checkString.test(str4)); // true
        System.out.println(str5 + " → " + checkString.test(str5)); // false, потому что начинается не на J или N

        System.out.println("\nЗадание 1.4. Лямбда выражение для HeavyBox");
        HeavyBox box = new HeavyBox(7);
        // отгрузка
        Consumer<HeavyBox> shipBox = b ->
                System.out.println("Отгрузили ящик с весом " + b.getWeight());
        // отправка
        Consumer<HeavyBox> sendBox = b ->
                System.out.println("Отправляем ящик с весом " + b.getWeight());
        // объединяем отгрузку и отправку
        Consumer<HeavyBox> processBox = shipBox.andThen(sendBox);
        processBox.accept(box);

        System.out.println("\nЗадание 1.5. Лямбда для Function");
        Function<Integer, String> checkNumber = n -> {
            if (n > 0) return "Положительное число";
            else if (n < 0) return "Отрицательное число";
            else return "Ноль";
        };

        System.out.println(checkNumber.apply(7));
        System.out.println(checkNumber.apply(-7));
        System.out.println(checkNumber.apply(0));

        System.out.println("\nЗадание 1.6. Лямбда для Supplier");
        Supplier<Integer> randomNumber = () -> new Random().nextInt(11);

        System.out.println("Случайное число: " + randomNumber.get());
        System.out.println("Случайное число: " + randomNumber.get());

        System.out.println("\nЗадание 2.  Работа с аннотациями и рефлексией");

        System.out.println("\nЗадание 2.1. Кастомная аннотация @DeprecatedEx");
        DeprecatedExHandler.inspect(OldService.class);

        System.out.println("\nЗадание 2.2. Кастомная сериализация в JSON с аннотацией @JsonField");
        User testUser = new User(101, "Иван Иванов", "Примечание");
        String json = JsonSerializer.toJson(testUser);
        System.out.println(json);
    }
}