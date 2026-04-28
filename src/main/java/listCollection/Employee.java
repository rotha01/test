package listCollection;

import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

//annotation

//@Setter
//@Getter
//@ToString

@Data // = setter + getter + toString
@AllArgsConstructor

public class Employee {
    private String id;
    private UUID uuid;
    private String name;
    private String email;
    private String password;
    private LocalDate datOfBirth;

//    public Employee(int id, UUID uuid, String name, String email, String password, LocalDate datOfBirth) {
//        this.id = id;
//        this.uuid = uuid;
//        this.name = name;
//        this.email = email;
//        this.password = password;
//        this.datOfBirth = datOfBirth;
//    }
//
//    @Override
//    public String toString() {
//        return "Employee{" +
//                "id=" + id +
//                ", uuid='" + uuid + '\'' +
//                ", name='" + name + '\'' +
//                ", email='" + email + '\'' +
//                ", password='" + password + '\'' +
//                ", datOfBirth=" + datOfBirth +
//                '}';
//    }

//    public int getId() {
//        return id;
//    }
//
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public String getUuid() {
//        return uuid;
//    }
//
//    public void setUuid(String uuid) {
//        this.uuid = uuid;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public String getPassword() {
//        return password;
//    }
//
//    public void setPassword(String password) {
//        this.password = password;
//    }
//
//    public LocalDate getDatOfBirth() {
//        return datOfBirth;
//    }
//
//    public void setDatOfBirth(LocalDate datOfBirth) {
//        this.datOfBirth = datOfBirth;
//    }
}
