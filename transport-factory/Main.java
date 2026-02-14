import java.util.Scanner;

// ===============================
// 1. Интерфейс IVehicle
// ===============================
interface IVehicle {
    void Drive();
    void Refuel();
}

// ===============================
// 2. Конкретные классы транспорта
// ===============================

// ---- Car ----
class Car implements IVehicle {
    private String brand;
    private String model;
    private String fuelType;

    public Car(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public void Drive() {
        System.out.println("Автомобиль " + brand + " " + model + " едет.");
    }

    @Override
    public void Refuel() {
        System.out.println("Автомобиль заправляется топливом: " + fuelType);
    }
}

// ---- Motorcycle ----
class Motorcycle implements IVehicle {
    private String type;
    private int engineVolume;

    public Motorcycle(String type, int engineVolume) {
        this.type = type;
        this.engineVolume = engineVolume;
    }

    @Override
    public void Drive() {
        System.out.println("Мотоцикл типа " + type + " едет.");
    }

    @Override
    public void Refuel() {
        System.out.println("Мотоцикл с объемом двигателя " + engineVolume + "cc заправляется.");
    }
}

// ---- Truck ----
class Truck implements IVehicle {
    private double loadCapacity;
    private int axles;

    public Truck(double loadCapacity, int axles) {
        this.loadCapacity = loadCapacity;
        this.axles = axles;
    }

    @Override
    public void Drive() {
        System.out.println("Грузовик с грузоподъемностью " + loadCapacity + " тонн едет.");
    }

    @Override
    public void Refuel() {
        System.out.println("Грузовик с " + axles + " осями заправляется.");
    }
}

// ---- Bus (новый тип) ----
class Bus implements IVehicle {
    private int passengerCapacity;
    private String fuelType;

    public Bus(int passengerCapacity, String fuelType) {
        this.passengerCapacity = passengerCapacity;
        this.fuelType = fuelType;
    }

    @Override
    public void Drive() {
        System.out.println("Автобус на " + passengerCapacity + " пассажиров едет.");
    }

    @Override
    public void Refuel() {
        System.out.println("Автобус заправляется топливом: " + fuelType);
    }
}

// ===============================
// 3. Абстрактная фабрика
// ===============================
abstract class VehicleFactory {
    public abstract IVehicle CreateVehicle();
}

// ===============================
// 4. Конкретные фабрики
// ===============================

class CarFactory extends VehicleFactory {
    private String brand;
    private String model;
    private String fuelType;

    public CarFactory(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public IVehicle CreateVehicle() {
        return new Car(brand, model, fuelType);
    }
}

class MotorcycleFactory extends VehicleFactory {
    private String type;
    private int engineVolume;

    public MotorcycleFactory(String type, int engineVolume) {
        this.type = type;
        this.engineVolume = engineVolume;
    }

    @Override
    public IVehicle CreateVehicle() {
        return new Motorcycle(type, engineVolume);
    }
}

class TruckFactory extends VehicleFactory {
    private double loadCapacity;
    private int axles;

    public TruckFactory(double loadCapacity, int axles) {
        this.loadCapacity = loadCapacity;
        this.axles = axles;
    }

    @Override
    public IVehicle CreateVehicle() {
        return new Truck(loadCapacity, axles);
    }
}

class BusFactory extends VehicleFactory {
    private int passengerCapacity;
    private String fuelType;

    public BusFactory(int passengerCapacity, String fuelType) {
        this.passengerCapacity = passengerCapacity;
        this.fuelType = fuelType;
    }

    @Override
    public IVehicle CreateVehicle() {
        return new Bus(passengerCapacity, fuelType);
    }
}

// ===============================
// 5. Main + пользовательский ввод
// ===============================

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        VehicleFactory factory = null;

        System.out.println("Выберите тип транспорта:");
        System.out.println("1 - Автомобиль");
        System.out.println("2 - Мотоцикл");
        System.out.println("3 - Грузовик");
        System.out.println("4 - Автобус");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {

            case 1:
                System.out.print("Введите марку: ");
                String brand = scanner.nextLine();

                System.out.print("Введите модель: ");
                String model = scanner.nextLine();

                System.out.print("Введите тип топлива: ");
                String fuel = scanner.nextLine();

                factory = new CarFactory(brand, model, fuel);
                break;

            case 2:
                System.out.print("Введите тип мотоцикла: ");
                String type = scanner.nextLine();

                System.out.print("Введите объем двигателя: ");
                int volume = scanner.nextInt();

                factory = new MotorcycleFactory(type, volume);
                break;

            case 3:
                System.out.print("Введите грузоподъемность (тонны): ");
                double capacity = scanner.nextDouble();

                System.out.print("Введите количество осей: ");
                int axles = scanner.nextInt();

                factory = new TruckFactory(capacity, axles);
                break;

            case 4:
                System.out.print("Введите вместимость пассажиров: ");
                int passengers = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Введите тип топлива: ");
                String busFuel = scanner.nextLine();

                factory = new BusFactory(passengers, busFuel);
                break;

            default:
                System.out.println("Неверный выбор.");
                System.exit(0);
        }

        IVehicle vehicle = factory.CreateVehicle();
        vehicle.Drive();
        vehicle.Refuel();

        scanner.close();
    }
}
