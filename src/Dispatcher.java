import java.util.Map;
import java.util.HashMap;

public class Dispatcher extends Person {
    private String phoneNum;
    private int hoursOfWork;
    private int salary;
    private Map<Integer, Bid> bids = new HashMap<>();

    public Dispatcher(String phoneNum, int hoursOfWork, int salary) {
        this.phoneNum = phoneNum;
        this.hoursOfWork = hoursOfWork;
        this.salary = salary;
    }

    public void addBid(Bid bid) {
        bids.put(bid.getId(), bid);
    }

    public boolean removeBid(int id) {
        return bids.remove(id) != null;
    }

    public int getHoursOfWork() {
        return hoursOfWork;
    }

    public void setHoursOfWork(int hoursOfWork) {
        this.hoursOfWork = hoursOfWork;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getSalary() {
        return salary;
    }

    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }

    public String getPhoneNum() {
        return phoneNum;
    }

    public Bid getBid(int id) {
        return bids.get(id);
    }

    public Map<Integer, Bid> getAllBids() {
        return new HashMap<>(bids);
    }

    public void printBids() {
        if (bids.isEmpty()) {
            System.out.println("У диспетчера " + getFIO() + " нет заявок");
        } else {
            System.out.println("Заявки диспетчера " + getFIO() + ":");
            bids.forEach((id, bid) ->
                    System.out.println(id + ". " + bid.getName() + " (Дата отправки: " + bid.getShipDate() + ")")
            );
        }
    }
}