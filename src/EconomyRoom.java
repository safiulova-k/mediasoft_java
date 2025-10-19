public class EconomyRoom extends Room {
    public EconomyRoom(int roomNumber, int maxPeople, boolean isBooked) {
        super(roomNumber, maxPeople, Prices.ECONOMY, isBooked);
    }
}

