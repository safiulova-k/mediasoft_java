import java.util.*;
import java.util.stream.Collectors;

public class CarDealership {
    private final List<Car> cars = new ArrayList<>();

    // добавление и проверка дубликатов по vin
    public boolean addCar(Car car) {
        boolean exists = cars.stream().anyMatch(c -> c.getVin().equalsIgnoreCase(car.getVin()));
        if (exists) return false;
        cars.add(car);
        return true;
    }

    // найти все машины производителя
    public List<Car> findByManufacturer(String manufacturer) {
        return cars.stream()
                .filter(c -> c.getManufacturer().equalsIgnoreCase(manufacturer))
                .collect(Collectors.toList());
    }

    // средняя цена определенного типа
    public double averagePriceByType(CarType type) {
        return cars.stream()
                .filter(c -> c.getType() == type)
                .mapToDouble(Car::getPrice)
                .average()
                .orElse(0.0);
    }

    // отсортировать от новых к старым
    public List<Car> sortedByYearDesc() {
        return cars.stream()
                .sorted(Comparator.comparingInt(Car::getYear).reversed())
                .collect(Collectors.toList());
    }

    // кол-во машин каждого типа
    public Map<CarType, Long> countByType() {
        return cars.stream()
                .collect(Collectors.groupingBy(Car::getType, () -> new EnumMap<>(CarType.class), Collectors.counting()));
    }

    // самая старая и самая новая машина
    public Optional<Car> oldestCar() { return cars.stream().min(Comparator.comparingInt(Car::getYear)); }
    public Optional<Car> newestCar() { return cars.stream().max(Comparator.comparingInt(Car::getYear)); }

    public List<Car> getAll() { return Collections.unmodifiableList(cars); }
}
