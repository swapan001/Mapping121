package entity.aadhar;
import  jakarta.persistence.*;
import entity.person.Person;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//import javax.persistence.Entity;
//import javax.persistence.Id;
//import javax.persistence.OneToOne;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor


public class Aadhar {
    @Id
    private long aadharId;
    private String address;
    @OneToOne(mappedBy = "aadhar")
    private Person person;
}

