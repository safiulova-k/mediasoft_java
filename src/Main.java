import java.util.*;
import java.time.Year;
import java.util.stream.Collectors;

public class Main {

    private static final Scanner in = new Scanner(System.in); //для доп задания

    public static void main(String[] args) {

        System.out.println("-№2.1 Массивы (Работа с парком машин)");

        Random random = new Random();
        int currentYear = Year.now().getValue();
        int[] years = new int[50];

        for (int i = 0; i < years.length; i++) {
            years[i] = 2000 + random.nextInt(26);
        }

        //машины после 2015 года
        System.out.println("Машины, выпущенные после 2015 года:");
        for (int year : years) {
            if (year > 2015) {
                System.out.print(year + " ");
            }
        }

        // средний возраст авто
        double totalAge = 0;
        for (int year : years) {
            totalAge += (currentYear - year);
        }

        double avgAge = totalAge / years.length;
        System.out.printf("\nСредний возраст автомобилей: %.2f лет", avgAge);

        System.out.println("\n\n-№2.2 Коллекции (Управление моделями)");

        List<String> models = new ArrayList<>(Arrays.asList(
                "Toyota Camry", "BMW X5", "Jaguar X-Type", "Tesla Model 3",
                "Lada Kalina", "BMW X5", "Tesla Model S", "Lexus LX 570",
                "Jaguar X-Type", "Renault Logan", "Chevrolet Lanos"
        ));

        System.out.println("Cписок моделей с дубликатами:");
        System.out.println(models);

        // меняем "Tesla" на "ELECTRO_CAR"
        for (int i = 0; i < models.size(); i++) {
            if (models.get(i).toLowerCase().contains("tesla")) {
                models.set(i, "ELECTRO_CAR");
            }
        }

        // удаляем дубликаты
        Set<String> uniqueModels = new HashSet<>(models);

        // сортируем в обратном алфавитном порядке
        List<String> sortedModels = new ArrayList<>(uniqueModels);
        sortedModels.sort(Comparator.reverseOrder());

        // выводим на экран
        System.out.println("\nСписок уникальных моделей в обратном алфавитном порядке:");
        System.out.println(sortedModels);

        // сохраняем в Set
        Set<String> finalSet = new HashSet<>(sortedModels); //порядок элементов поменяется(( чтобы не менялся можно использовать LinkedHashSet
        System.out.println("\nМодели сохранены в Set:");
        System.out.println(finalSet);

        System.out.println("\n-№2.3 Equals/hashCode (Сравнение автомобилей)");

        Set<Car> cars = new HashSet<>();

        cars.add(new Car("VIN001", "Camry", "Toyota", 2020, 40000, 2300000));
        cars.add(new Car("VIN002", "X5", "BMW", 2023, 15000, 5300000));
        cars.add(new Car("VIN003", "Model 3", "Tesla", 2022, 20000, 4500000));
        cars.add(new Car("VIN001", "Camry", "Toyota", 2020, 53200, 3250000)); // дубликат по vin, не добавится в hashset
        cars.add(new Car("VIN005", "X5", "BMW", 2023, 15000, 5300000)); //полная копия второй машины, но разные vin, добавится в hashset

        System.out.println("Список машин в HashSet (без дубликатов по vin):");
        for (Car car : cars) {
            System.out.println(car);
        }

        List<Car> sortedCars = new ArrayList<>(cars);
        Collections.sort(sortedCars);

        System.out.println("\nМашины после сортировки (от новых к старым):");
        for (Car car : sortedCars) {
            System.out.println(car);
        }

        System.out.println("\n-№2.4 Stream API (Анализ автопарка)");

        List<Car> carsList = Arrays.asList(
                new Car("VIN001", "Camry",   "Toyota", 2021, 58000, 2300000),
                new Car("VIN002", "X5",      "BMW",    2023, 15000, 5300000),
                new Car("VIN003", "A6",      "Audi",   2020, 64000, 3000000),
                new Car("VIN004", "Land Cruiser", "Toyota",  2022, 18000, 4600000),
                new Car("VIN005", "Rio",     "Kia",    2019, 52000, 1200000),
                new Car("VIN006", "Solaris", "Hyundai",2020, 52000, 1350000),
                new Car("VIN007", "Q7",      "Audi",   2021, 35000, 4000000),
                new Car("VIN008", "RAV4",    "Toyota", 2022, 22000, 2800000),
                new Car("VIN009", "X-Type",      "Jaguar",   2009, 53000, 650000),
                new Car("VIN0010", "Kalina",    "Lada", 2022, 22000, 500000)
        );

        // машины с пробегом меньше 50000км
        List<Car> lowMileage = carsList.stream()
                .filter(c -> c.getMileage() < 50000)
                .collect(Collectors.toList());
        System.out.println("Машины с пробегом < 50 000 км:");
        lowMileage.forEach(System.out::println);

        // по убыванию цены
        List<Car> byPriceDesc = carsList.stream()
                .sorted(Comparator.comparingDouble(Car::getPrice).reversed())
                .collect(Collectors.toList());
        System.out.println("\nОтсортировано по цене (по убыванию):");
        byPriceDesc.forEach(System.out::println);

        // 3) топ-3 самые дорогие
        List<Car> top3 = carsList.stream()
                .sorted(Comparator.comparingDouble(Car::getPrice).reversed())
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("\nТоп-3 самые дорогие машины:");
        top3.forEach(System.out::println);

        // средний пробег всех машин
        double avgMileage = carsList.stream()
                .mapToInt(Car::getMileage)
                .average()
                .orElse(0.0);
        System.out.printf("\nСредний пробег всех машин: %.2f км%n", avgMileage);

        // группировка по производителю
        Map<String, List<Car>> byManufacturer = carsList.stream()
                .collect(Collectors.groupingBy(
                        Car::getManufacturer,
                        TreeMap::new, // для алфавитного порядка ключей
                        Collectors.toList()
                ));
        System.out.println("\nГруппировка по производителю:");
        byManufacturer.forEach((brand, list) -> {
            System.out.println("- " + brand + ":");
            list.forEach(car -> System.out.println("   " + car));
        });

        System.out.println("\n\n-Доп. задание по всем темам* (Автоцентр – реализация системы)");

        CarDealership dealer = new CarDealership();

        dealer.addCar(new Car("VIN100", "Camry", "Toyota", 2021, 58000, 2300000, CarType.SEDAN));
        dealer.addCar(new Car("VIN101", "X5", "BMW", 2023, 15000, 5300000, CarType.SUV));
        dealer.addCar(new Car("VIN102", "Model 3", "Tesla", 2022, 20000, 4500000, CarType.ELECTRIC));
        dealer.addCar(new Car("VIN103", "RAV4", "Toyota", 2022, 22000, 2800000, CarType.CROSSOVER));
        dealer.addCar(new Car("VIN104", "Rio", "Kia", 2019, 52000, 1200000, CarType.SEDAN));

        while (true) {
            printMenu();
            String choice = in.nextLine().trim();

            switch (choice) {
                case "1":
                    addCarFlow(dealer);
                    break;

                case "2":
                    System.out.print("Производитель: ");
                    String brand = in.nextLine().trim();
                    List<Car> found = dealer.findByManufacturer(brand);
                    if (found.isEmpty()) System.out.println("Ничего не найдено.");
                    else found.forEach(System.out::println);
                    break;

                case "3":
                    CarType typeForAvg = askType();
                    double avg = dealer.averagePriceByType(typeForAvg);
                    System.out.printf("Средняя цена для %s: %.2f ₽%n", typeForAvg, avg);
                    break;

                case "4":
                    dealer.sortedByYearDesc().forEach(System.out::println);
                    break;

                case "5":
                    System.out.println("Количество машин по типам:");
                    dealer.countByType().forEach((t, cnt) ->
                            System.out.printf("- %s: %d%n", t, cnt));

                    dealer.oldestCar().ifPresentOrElse(
                            c -> System.out.println("Самая старая: " + c),
                            () -> System.out.println("Самая старая: нет данных")
                    );

                    dealer.newestCar().ifPresentOrElse(
                            c -> System.out.println("Самая новая: " + c),
                            () -> System.out.println("Самая новая: нет данных")
                    );
                    break;

                case "6":
                    System.out.println("Все машины:");
                    dealer.getAll().forEach(System.out::println);
                    break;

                case "0":
                    System.out.println("Выход из меню автосалона.");
                    return;

                default:
                    System.out.println("Неверный пункт меню, попробуйте снова.");
            }

            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("=== Меню автосалона ===");
        System.out.println("1) Добавить машину");
        System.out.println("2) Найти все машины указанного производителя");
        System.out.println("3) Средняя цена машин определенного типа");
        System.out.println("4) Отсортировать по году выпуска от новых к старым");
        System.out.println("5) Статистика (кол-во каждого типа, самая старая и самая новая)");
        System.out.println("6) Показать все машины");
        System.out.println("0) Выход");
        System.out.print("Ваш выбор: ");
    }

    private static void addCarFlow(CarDealership dealer) {
        try {
            System.out.print("VIN: ");
            String vin = in.nextLine().trim();

            System.out.print("Модель: ");
            String model = in.nextLine().trim();

            System.out.print("Производитель: ");
            String manufacturer = in.nextLine().trim();

            System.out.print("Год выпуска: ");
            int year = Integer.parseInt(in.nextLine().trim());

            System.out.print("Пробег (км): ");
            int mileage = Integer.parseInt(in.nextLine().trim());

            System.out.print("Цена (₽): ");
            double price = Double.parseDouble(in.nextLine().trim());

            CarType type = askType();

            boolean ok = dealer.addCar(new Car(vin, model, manufacturer, year, mileage, price, type));
            System.out.println(ok ? "Машина добавлена." : "VIN уже существует — не добавлено.");
        } catch (NumberFormatException e) {
            System.out.println("Ошибка ввода числа. Добавление отменено.");
        }
    }

    private static CarType askType() {
        while (true) {
            System.out.println("Доступные типы: " + Arrays.toString(CarType.values()));
            System.out.print("Введите тип (например, SEDAN, SUV, ELECTRIC): ");
            String t = in.nextLine().trim().toUpperCase();
            try {
                return CarType.valueOf(t);
            } catch (IllegalArgumentException e) {
                System.out.println("Неизвестный тип. Повторите ввод.");
            }
        }
    }
}