package Pratikum_04232026;

public class Author {
    private final String name;
    private String email;
    private final char gender;

    // Constructor
    public Author(String name, String email, char gender) {
        this.name = name;
        this.email = email;
        this.gender = gender;
    }

    // Getter
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public char getGender() {
        return gender;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void displayInfo() {
        System.out.println("Nama   : " + name);
        System.out.println("Email  : " + email);
        System.out.println("Gender : " + gender);
    }
    @Override
    public String toString() {
        return name + " (" + gender + ") at " + email;
    }
}