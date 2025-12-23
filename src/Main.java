import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Statement statement = new Statement();

        while (true) {
            System.out.println("\n=== СИСТЕМА ЗАЯВОК ===");
            System.out.println("1. Добавить квартиросъемщика");
            System.out.println("2. Создать заявку");
            System.out.println("3. Показать всех квартиросъемщиков");
            System.out.println("4. Показать все заявки");
            System.out.println("5. Создать ведомость");
            System.out.println("0. Выход");
            System.out.print("Выберите: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addTenant(scanner, statement);
                    break;
                case 2:
                    createBid(scanner, statement);
                    break;
                case 3:
                    statement.printAllTenants();
                    break;
                case 4:
                    statement.getRegistrationPlan().printAllBids();
                    break;
                case 5:
                    createStatement(scanner, statement);
                    break;
                case 0:
                    System.out.println("Выход");
                    return;
                default:
                    System.out.println("Неверный выбор");
            }
        }
    }

    private static void addTenant(Scanner scanner, Statement statement) {
        System.out.println("\nДобавление квартиросъемщика:");

        System.out.print("Фамилия: ");
        String lastName = scanner.nextLine();

        System.out.print("Имя: ");
        String firstName = scanner.nextLine();

        System.out.print("Отчество: ");
        String middleName = scanner.nextLine();

        System.out.print("Город: ");
        String city = scanner.nextLine();

        System.out.print("Улица: ");
        String street = scanner.nextLine();

        System.out.print("Дом: ");
        int house = scanner.nextInt();

        System.out.print("Квартира: ");
        int flat = scanner.nextInt();
        scanner.nextLine();

        Tenant tenant = new Tenant(city, street, house, flat);
        tenant.setLastName(lastName);
        tenant.setFirstName(firstName);
        tenant.setMiddleName(middleName);

        statement.addTenant(tenant);
        System.out.println("Добавлен!");
    }

    private static void createBid(Scanner scanner, Statement statement) {
        System.out.println("\nСоздание заявки:");

        // Показываем всех квартиросъемщиков
        statement.printAllTenants();

        System.out.print("Выберите ID квартиросъемщика: ");
        int tenantId = scanner.nextInt();
        scanner.nextLine();

        Tenant tenant = statement.getTenant(tenantId);
        if (tenant == null) {
            System.out.println("Ошибка: квартиросъемщик не найден!");
            return;
        }

        System.out.print("Название заявки: ");
        String name = scanner.nextLine();

        System.out.print("Тип работ: ");
        String type = scanner.nextLine();

        System.out.print("Масштаб: ");
        String scale = scanner.nextLine();

        System.out.print("Время выполнения: ");
        String time = scanner.nextLine();

        System.out.print("Дата отправки: ");
        String date = scanner.nextLine();

        Bid bid = new Bid(type, scale, time, date, name);
        statement.getRegistrationPlan().addBid(tenant, bid);

        System.out.println("Заявка создана! ID: " + bid.getId());
    }

    private static void createStatement(Scanner scanner, Statement statement) {
        System.out.println("\nСоздание ведомости:");

        statement.printAllTenants();

        System.out.print("Выберите ID квартиросъемщика: ");
        int tenantId = scanner.nextInt();
        scanner.nextLine();

        Tenant tenant = statement.getTenant(tenantId);
        if (tenant == null) {
            System.out.println("Ошибка: квартиросъемщик не найден!");
            return;
        }

        statement.createStatement(tenant);
    }
}