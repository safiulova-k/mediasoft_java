public class StandardRoom extends ProRoom{
    public StandardRoom(int roomNumber, int maxPeople, boolean isBooked) {
        super(roomNumber, maxPeople, Prices.STANDARD, isBooked);
    }
    public StandardRoom(int roomNumber, boolean isBooked) {
        super(roomNumber, Prices.STANDARD, isBooked);
    }
}
