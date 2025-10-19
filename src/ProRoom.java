public abstract class ProRoom extends Room {
    public ProRoom(int roomNumber, int maxPeople, Prices price, boolean isBooked) {
        super(roomNumber, maxPeople, price, isBooked);
    }

    public ProRoom(int roomNumber, Prices price, boolean isBooked) {
        super(roomNumber, price, isBooked);
    }
}
