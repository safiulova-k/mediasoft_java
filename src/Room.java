import java.util.Random;

public abstract class Room {
    private int roomNumber;
    private int maxPeople;
    private int pricePerNight;
    private boolean isBooked;

    public Room(int roomNumber, int maxPeople, Prices price, boolean isBooked) {
        this.roomNumber = roomNumber;
        this.maxPeople = maxPeople;
        this.pricePerNight = price.getPrice();
        this.isBooked = isBooked;
    }

    // кол-во человек генерируется рандомно
    public Room(int roomNumber, Prices price, boolean isBooked) {
        Random random = new Random();
        this.roomNumber = roomNumber;
        this.maxPeople = 1 + random.nextInt(5); // 1-5 человек
        this.pricePerNight = price.getPrice();
        this.isBooked = isBooked;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }

    @Override
    public String toString() {
        return "Комната №" + roomNumber +
                " | Вместимость: " + maxPeople +
                " | Цена: " + pricePerNight + "₽/ночь" +
                " | Забронирована: " + (isBooked ? "Да" : "Нет");
    }
}
