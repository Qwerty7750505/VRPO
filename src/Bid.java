public class Bid {
    private int id;
    private String typeOfWork;
    private String scaleOfWork;
    private String completeTime;
    final String shipDate;
    private String name;
    private static int idn = 0;

    public Bid(String typeOfWork, String scaleOfWork, String completeTime, String shipDate, String name) {
        this.typeOfWork = typeOfWork;
        this.scaleOfWork = scaleOfWork;
        this.completeTime = completeTime;
        this.shipDate = shipDate;
        this.name = name;
        idn++;
        this.id = idn;
    }

    public int getId() {
        return id;
    }

    public String getTypeOfWork() {
        return typeOfWork;
    }

    public void setTypeOfWork(String typeOfWork) {
        this.typeOfWork = typeOfWork;
    }

    public String getCompleteTime() {
        return completeTime;
    }

    public void setCompleteTime(String completeTime) {
        this.completeTime = completeTime;
    }

    public String getScaleOfWork() {
        return scaleOfWork;
    }

    public void setScaleOfWork(String scaleOfWork) {
        this.scaleOfWork = scaleOfWork;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getShipDate() {
        return shipDate;
    }

    @Override
    public String toString() {
        return "Заявка #" + id + ": " + name + " (Дата: " + shipDate + ")";
    }
}