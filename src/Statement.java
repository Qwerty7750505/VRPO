import java.util.HashMap;
import java.util.Map;

public class Statement {
    RegistrationPlan registrationPlan = new RegistrationPlan();
    private Map<Integer, Tenant> tenants = new HashMap<>();
    private int tenantCounter = 1;

    public void addTenant(Tenant tenant) {
        tenants.put(tenantCounter++, tenant);
    }

    public Tenant getTenant(int id) {
        return tenants.get(id);
    }

    public int getTenantCounter() {
        return tenantCounter - 1;
    }

    public void printAllTenants() {
        if (tenants.isEmpty()) {
            System.out.println("Нет квартиросъемщиков");
            return;
        }

        System.out.println("\nКвартиросъемщики:");
        tenants.forEach((id, tenant) ->
                System.out.println(id + ". " + tenant.getFIO() + " (" + tenant.getCity() + ")")
        );
    }

    public void createStatement(Tenant tenant) {
        Bid bid = registrationPlan.getBidTenantMap().get(tenant);

        if (bid == null) {
            System.out.println("У " + tenant.getFIO() + " нет заявок!");
            return;
        }

        System.out.println("\n=== ВЕДОМОСТЬ ===");
        System.out.println("Квартиросъемщик: " + tenant.getFIO());
        System.out.println("Адрес: " + tenant.getFullAddress());
        System.out.println("Заявка: " + bid.getName());
        System.out.println("Тип работ: " + bid.getTypeOfWork());
        System.out.println("Масштаб: " + bid.getScaleOfWork());
        System.out.println("Срок: " + bid.getCompleteTime());
        System.out.println("Дата: " + bid.getShipDate());
    }

    public RegistrationPlan getRegistrationPlan() {
        return registrationPlan;
    }
}