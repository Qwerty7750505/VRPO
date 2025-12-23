import java.util.Map;
import java.util.HashMap;

public class RegistrationPlan {
    private Map<Integer, Brigade> brigades = new HashMap<>();
    private Map<Integer, Bid> bids = new HashMap<>();
    private Map<Tenant, Bid> bidTenantMap = new HashMap<>();
    private Map<Tenant, Dispatcher> tenantDispatcherMap = new HashMap<>();
    private Map<Dispatcher, Brigade> dispatcherBrigadeMap = new HashMap<>();

    public void addBid(Tenant tenant, Bid bid) {
        bids.put(bid.getId(), bid);
        bidTenantMap.put(tenant, bid);
    }

    public void assignDispatcher(Tenant tenant, Dispatcher dispatcher) {
        tenantDispatcherMap.put(tenant, dispatcher);
        Bid bid = bidTenantMap.get(tenant);
        if (bid != null) {
            dispatcher.addBid(bid);
        }
    }

    public void createBrigadeForDispatcher(Dispatcher dispatcher, String formDate) {
        Brigade brigade = new Brigade(formDate);
        brigades.put(brigade.id, brigade);
        dispatcherBrigadeMap.put(dispatcher, brigade);
    }

    public void printBrigade(int brigadeId) {
        Brigade brigade = brigades.get(brigadeId);
        if (brigade != null) {
            System.out.println(brigade);
        } else {
            System.out.println("Бригада с ID " + brigadeId + " не найдена");
        }
    }

    public void printAllBrigades() {
        if (brigades.isEmpty()) {
            System.out.println("Нет созданных бригад");
        } else {
            System.out.println("Все бригады:");
            brigades.forEach((id, brigade) ->
                    System.out.println(id + ". " + brigade)
            );
        }
    }

    public Map<Tenant, Bid> getBidTenantMap() {
        return new HashMap<>(bidTenantMap);
    }

    public Bid getBid(int id) {
        return bids.get(id);
    }

    public void printAllBids() {
        if (bids.isEmpty()) {
            System.out.println("Нет заявок");
        } else {
            System.out.println("Все заявки:");
            bids.forEach((id, bid) ->
                    System.out.println(id + ". " + bid.getName() + " (Дата отправки: " + bid.getShipDate() + ")")
            );
        }
    }

    public Map<Tenant, Dispatcher> getTenantDispatcherMap() {
        return new HashMap<>(tenantDispatcherMap);
    }

    public Map<Dispatcher, Brigade> getDispatcherBrigadeMap() {
        return new HashMap<>(dispatcherBrigadeMap);
    }

    public Brigade getBrigade(int id) {
        return brigades.get(id);
    }
}