import java.util.Objects;

public class Car implements Comparable<Car> {
    private String vin;
    private String model;
    private String manufacturer;
    private int year;
    private int mileage;
    private double price;
    private CarType type; //для доп задания

    public Car(String vin, String model, String manufacturer, int year, int mileage, double price, CarType type) {
        this.vin = vin;
        this.model = model;
        this.manufacturer = manufacturer;
        this.year = year;
        this.mileage = mileage;
        this.price = price;
        this.type = type;
    }

    public String getVin() { return vin; }
    public String getModel() { return model; }
    public String getManufacturer() { return manufacturer; }
    public int getYear() { return year; }
    public int getMileage() { return mileage; }
    public double getPrice() { return price; }
    public CarType getType() { return type; }

    // перегруженный конструктор без типа машины (для заданий 2.3, 2.4)
    public Car(String vin, String model, String manufacturer, int year, int mileage, double price) {
        this(vin, model, manufacturer, year, mileage, price, CarType.UNKNOWN);
    }

    // переопределяем equals и hashCode, чтобы сравнивать только по VIN
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Car)) return false;
        Car car = (Car) o;
        return Objects.equals(vin, car.vin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vin);
    }

    // задаем сравнение по году выпуска от новых к старым
    @Override
    public int compareTo(Car other) {
        return Integer.compare(other.year, this.year);
    }

    @Override
    public String toString() {
        return String.format("%s %s (%d г.) | VIN: %s | Пробег: %d км | Цена: %.2f ₽ | Тип: %s",
                manufacturer, model, year, vin, mileage, price, type);
    }
}
