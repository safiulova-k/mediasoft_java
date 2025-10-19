public class PremiumRoomService<T extends LuxRoom>
        implements RoomService<T>, LuxRoomService<T> {

    // переиспользуем базовый интерфейс, чтобы этот класс тоже имел базовый функционал
    private final RoomService<Room> base = new HotelRoomService();

    @Override
    public void clean(T room) {
        base.clean(room);
    }

    @Override
    public void reserve(T room) {
        base.reserve(room);
    }

    @Override
    public void free(T room) {
        base.free(room);
    }

    @Override
    public void foodDelivery(T room) {
        System.out.println("Доставка еды в " + room.getClass().getSimpleName()
                + " №" + room.getRoomNumber());
    }
}
