package library.models;

public class Author {
    private int id;
    private String firstName;
    private String lastName;
    private String country;

    public Author(int id, String firstName, String lastName, String country) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.country = country;
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getCountry() {
        return country;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    @Override
    public String toString() {
        return "Автор:" +
                "\n  ID: " + id +
                "\n  Имя: " + firstName +
                "\n  Фамилия: " + lastName +
                "\n  Страна: " + country;
    }
}
