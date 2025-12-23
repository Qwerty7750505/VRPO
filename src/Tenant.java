public class Tenant extends Person {
    private String city;
    private String street;
    private int numberOfHouse;
    private int numberOfFlat;

    public Tenant(String city, String street, int numberOfHouse, int numberOfFlat) {
        this.city = city;
        this.street = street;
        this.numberOfHouse = numberOfHouse;
        this.numberOfFlat = numberOfFlat;
    }

    public String getFullAddress() {
        return city + ", " + street + ", д." + numberOfHouse + ", кв." + numberOfFlat;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public int getNumberOfFlat() {
        return numberOfFlat;
    }

    public void setNumberOfFlat(int numberOfFlat) {
        this.numberOfFlat = numberOfFlat;
    }

    public int getNumberOfHouse() {
        return numberOfHouse;
    }

    public void setNumberOfHouse(int numberOfHouse) {
        this.numberOfHouse = numberOfHouse;
    }
}