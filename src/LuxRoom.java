public class LuxRoom extends ProRoom{
    public LuxRoom(int roomNumber, int maxPeople, boolean isBooked) {
        super(roomNumber, maxPeople, Prices.LUX, isBooked);
    }
    public LuxRoom(int roomNumber, int maxPeople, Prices price, boolean isBooked) { //это конструктор для создания ультра люкс рума
        super(roomNumber, maxPeople, price, isBooked);
    }
}
