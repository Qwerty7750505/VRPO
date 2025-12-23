public class Brigade {
    final String formDate;
    static int idCount = 1;
    final int id;
    private String status = "Сформирована";

    public Brigade(String formDate) {
        this.formDate = formDate;
        this.id = idCount;
        idCount++;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public String getAddress(Tenant tenant) {
        return "Город " + tenant.getCity() + ", улица " + tenant.getStreet() +
                ", дом " + tenant.getNumberOfHouse() + ", квартира " + tenant.getNumberOfFlat();
    }

    @Override
    public String toString() {
        return "Бригада #" + id + " (Дата формирования: " + formDate + ", Статус: " + status + ")";
    }
}