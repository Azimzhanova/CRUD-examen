import java.time.LocalDate;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HouseService service = new HouseService();

        System.out.println("~~~ CREATE ~~~~");
        System.out.print("Enter house ID: ");
        long id = sc.nextLong();

        System.out.print("Enter address: ");
        String address = sc.next();

        System.out.print("Enter number of rooms: ");
        int room = sc.nextInt();

        System.out.print("Enter price: ");
        double price = sc.nextDouble();

        System.out.print("Choode house type (1 - APARTMENT, 2 - VILLA, 3 - COTTAGE): ");
        int typeChoice = sc.nextInt();
        HouseType type = switch (typeChoice){
            case 1 -> type = HouseType.APARTMENT;
            case 2 -> type = HouseType.VILLA;
            case 3 -> type = HouseType.COTTAGE;
            default -> null;
        };

        System.out.print("Enter built year: ");
        int year = sc.nextInt();
        System.out.print("Enter built month: ");
        int month = sc.nextInt();
        System.out.print("Enter built day: ");
        int day = sc.nextInt();

        LocalDate builtDate = LocalDate.of(year, month, day);

        House house = new House(id,address,room,price,type,builtDate);
        System.out.println(service.createHouse(house));



        //READ by id
        System.out.println("\n---- Find house by ID -----");
        House found = service.getHouseById(id);
        System.out.println(found != null ? found : " House not found!");

        //read get all
        System.out.println("~~~ READ get all~~~ ");
        House[] allHouses = service.getAllHouses();
        for (House h : allHouses){
            System.out.println(h);
        }

        //UPDATE
        System.out.print("\n~~~ UPDATE ~~~~");
        sc.nextLine();
        System.out.print("\nEnter new address: ");
        String newAddress = sc.nextLine();

        System.out.print("\nEnter number of rooms: ");
        int newRoom = sc.nextInt();

        System.out.print("\nEnter new price: ");
        double newPrice = sc.nextDouble();

        System.out.print("Choose house type (1 - APARTMENT, 2 - VILLA, 3 - COTTAGE): ");
        int newTypeChoice = sc.nextInt();
        HouseType newType = switch (newTypeChoice) {
            case 1 -> HouseType.APARTMENT;
            case 2 -> HouseType.VILLA;
            case 3 -> HouseType.COTTAGE;
            default -> null;
        };

        System.out.print("Enter built year: ");
        int newYear = sc.nextInt();
        System.out.print("Enter built month: ");
        int newMonth = sc.nextInt();
        System.out.print("Enter built day: ");
        int newDay = sc.nextInt();

        LocalDate newBuiltDate = LocalDate.of(newYear, newMonth, newDay);

        House newHouse = new House(id, newAddress, newRoom, newPrice, newType, newBuiltDate);

        System.out.println(service.updateHouse(id, newHouse));
        System.out.println(service.getHouseById(id));

        //DELETE
        System.out.print("\n~~~~ DELETE ~~~");
        System.out.println("\nEnter ID of house to delete: ");
        long deleted = sc.nextLong();
        System.out.println(service.deleteHouse(deleted));


    }
}