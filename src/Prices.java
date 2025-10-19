public enum Prices {
    ECONOMY(1800),
    STANDARD(3000),
    LUX(5500),
    ULTRALUX(9000);

    private final int price;

    Prices(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}
