import java.util.Scanner;
interface IVehicle {
    void drive();
    void refuel();
}
class Kolik implements IVehicle {
    private String brand;
    private String model;
    private String fuelType;

    public Kolik(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public void drive() {
        System.out.println("Driving car: " + brand + " " + model);
    }

    @Override
    public void refuel() {
        System.out.println("Refueling car with " + fuelType);
    }
}
class Motorcycle implements IVehicle {
    private String type;
    private int engineVolume;

    public Motorcycle(String type, int engineVolume) {
        this.type = type;
        this.engineVolume = engineVolume;
    }

    @Override
    public void drive() {
        System.out.println("Riding " + type + " motorcycle with " + engineVolume + "cc engine.");
    }
    @Override
    public void refuel() {
        System.out.println("Refueling motorcycle.");
    }
}
class JukKoligi implements IVehicle {
    private int capacity;
    private int axles;

    public JukKoligi(int capacity, int axles) {
        this.capacity = capacity;
        this.axles = axles;
    }

    @Override
    public void drive() {
        System.out.println("Driving truck with capacity " + capacity + " tons and " + axles + " axles.");
    }

    @Override
    public void refuel() {
        System.out.println("Refueling truck with diesel.");
    }
}
class Abtobus implements IVehicle {
    private int seats;
    private String route;

    public Abtobus(int seats, String route) {
        this.seats = seats;
        this.route = route;
    }

    @Override
    public void drive() {
        System.out.println("Driving bus with " + seats + " seats on route " + route);
    }

    @Override
    public void refuel() {
        System.out.println("Refueling bus with gas.");
    }
}
abstract class VehicleFactory {
    public abstract IVehicle createVehicle();
}
class KolikFactory extends VehicleFactory {
    private String brand;
    private String model;
    private String fuelType;

    public KolikFactory(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public IVehicle createVehicle() {
        return new Kolik(brand, model, fuelType);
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
    public IVehicle createVehicle() {
        return new Motorcycle(type, engineVolume);
    }
}
class TruckFactory extends VehicleFactory {
    private int capacity;
    private int axles;

    public TruckFactory(int capacity, int axles) {
        this.capacity = capacity;
        this.axles = axles;
    }

    @Override
    public IVehicle createVehicle() {
        return new JukKoligi(capacity, axles);
    }
}
class AbtobusFactory extends VehicleFactory {
    private int seats;
    private String route;

    public AbtobusFactory(int seats, String route) {
        this.seats = seats;
        this.route = route;
    }

    @Override
    public IVehicle createVehicle() {
        return new Abtobus(seats, route);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Транспорт түрін таңда: 1 - Car, 2 - Motorcycle, 3 - Truck, 4 - Bus");
        int choice = sc.nextInt();
        sc.nextLine();

        VehicleFactory factory = null;

        switch (choice) {
            case 1:
                System.out.print("Введите марку автомобиля: ");
                String brand = sc.nextLine();
                System.out.print("Введите модель автомобиля: ");
                String model = sc.nextLine();
                System.out.print("Введите тип топлива: ");
                String fuel = sc.nextLine();
                factory = new KolikFactory(brand, model, fuel);
                break;

            case 2:
                System.out.print("Введите тип мотоцикла (спортивный/туристический): ");
                String type = sc.nextLine();
                System.out.print("Введите объем двигателя: ");
                int volume = sc.nextInt();
                factory = new MotorcycleFactory(type, volume);
                break;

            case 3:
                System.out.print("Введите грузоподъемность (тонны): ");
                int capacity = sc.nextInt();
                System.out.print("Введите количество осей: ");
                int axles = sc.nextInt();
                factory = new TruckFactory(capacity, axles);
                break;

            case 4:
                System.out.print("Введите количество мест в автобусе: ");
                int seats = sc.nextInt();
                sc.nextLine();
                System.out.print("Введите маршрут автобуса: ");
                String route = sc.nextLine();
                factory = new AbtobusFactory(seats, route);
                break;

            default:
                System.out.println("Дұрыс емес таңдау!");
                return;
        }
        IVehicle vehicle = factory.createVehicle();
        vehicle.drive();
        vehicle.refuel();
    }
}

