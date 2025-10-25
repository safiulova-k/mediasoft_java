import java.lang.reflect.Method;

public class DeprecatedExHandler {

    public static void inspect(Class<?> clazz) {
        // проверяем сам класс
        if (clazz.isAnnotationPresent(DeprecatedEx.class)) {
            DeprecatedEx ann = clazz.getAnnotation(DeprecatedEx.class);
            System.out.println("! класс '" + clazz.getSimpleName()
                    + "' устарел – альтернатива: '" + ann.message() + "'");
        }

        // проверяем методы
        for (Method m : clazz.getDeclaredMethods()) {
            if (m.isAnnotationPresent(DeprecatedEx.class)) {
                DeprecatedEx ann = m.getAnnotation(DeprecatedEx.class);
                System.out.println("! метод '" + m.getName()
                        + "' устарел – альтернатива: '" + ann.message() + "'");
            }
        }
    }
}
