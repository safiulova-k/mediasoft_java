public class HotelRoomService implements RoomService<Room> {

    @Override
    public void clean(Room room) {
        System.out.println("В комнате №" + room.getRoomNumber() + " убрано.");
    }

    @Override
    public void reserve(Room room) {
        if (room.isBooked()) {
            throw new RoomAlreadyBookedException(
                    "Ошибка! Комната №" + room.getRoomNumber() + " уже зарезервирована :("
            );
        }
        room.setBooked(true);
        System.out.println("Комната №" + room.getRoomNumber() + " успешно зарезервирована.");
    }

    @Override
    public void free(Room room) {
        if (room.isBooked()) {
            room.setBooked(false);
            System.out.println("Комната №" + room.getRoomNumber() + " освобождена.");
        } else {
            System.out.println("Комната №" + room.getRoomNumber() + " уже свободна.");
        }
    }
}
