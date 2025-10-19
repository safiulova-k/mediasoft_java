import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        HotelRoomService service = new HotelRoomService();
        PremiumRoomService<LuxRoom> luxService = new PremiumRoomService<>();
        PremiumRoomService<UltraLuxRoom> ultraService = new PremiumRoomService<>();

        // создаём все возможные комнаты
        List<Room> rooms = Arrays.asList(
                new EconomyRoom(101, 2, true), //на этой комнате должна вылететь ошибка при брони
                new StandardRoom(102, 3,false),
                new LuxRoom(103, 4,  false),
                new UltraLuxRoom(104, 5,  false)
        );

        for (Room room : rooms) {
            System.out.println("\nКомната " + room.getClass().getSimpleName() + " №" + room.getRoomNumber());
            System.out.println(room);

            // бронь
            try {
                service.reserve(room);
            } catch (RoomAlreadyBookedException ex) {
                System.out.println("Поймано исключение: " + ex.getMessage());
            }

            // уборка
            service.clean(room);

            // освобождение
            service.free(room);

            //еще раз бронь
            service.reserve(room);

            System.out.println("Текущее состояние комнаты: " + room);
        }

        // еще один тест с конкретной комнатой, тут попробую конструктор, который генерирует вместимость
        System.out.println("\nЕще один тест комнаты");
        StandardRoom standart = new StandardRoom(117, true);
        System.out.println("Текущее состояние комнаты: " + standart);
        service.free(standart);
        service.clean(standart);
        System.out.println("Текущее состояние комнаты: " + standart);

        //доп задание
        LuxRoom lux = new LuxRoom(110, 3, false);
        UltraLuxRoom ultra = new UltraLuxRoom(111,2, false);

        System.out.println("\nТест доп задания");

        // базовые операции
        luxService.reserve(lux);
        ultraService.clean(ultra);

        // доставка в люкс и его наследника
        luxService.foodDelivery(lux);
        ultraService.foodDelivery(ultra);

        // проверка что в не люксовых комнатах доставка не сработает, тут программа не скомпилируется
        //PremiumRoomService<EconomyRoom> wrongService = new PremiumRoomService<>(); //java: type argument EconomyRoom is not within bounds of type-variable T
        //EconomyRoom econom = new EconomyRoom(101, 3,false);
        //luxService.foodDelivery(econom); //java: incompatible types: EconomyRoom cannot be converted to LuxRoom
    }
}
