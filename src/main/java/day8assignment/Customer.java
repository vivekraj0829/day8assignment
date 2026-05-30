package day8assignment;
import java.time.LocalDate;

public class Customer {
    String customerId;
    String name;
    String email;
    String phoneNumber;
    String city;
    boolean isPrimeMember;
    LocalDate registrationDate;

    public Customer(String customerId, String name, String city, boolean isPrimeMember) {
        this.customerId = customerId;
        this.name = name;
        this.city = city;
        this.isPrimeMember = isPrimeMember;
        this.registrationDate = LocalDate.now();
    }
}