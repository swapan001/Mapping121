package entity.person;
import  jakarta.persistence.*;
import entity.aadhar.Aadhar;
import lombok.*;

//import javax.persistence.Entity;
//import javax.persistence.Id;
//import javax.persistence.JoinColumn;
//import javax.persistence.OneToOne;

@Getter
@Setter
@ToString(exclude = "aadhar")   //excluding aadhar cause there method recursive calling is happening and as a result stack overflow during execution
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Person {
    @Id
    private int id;
    private String name;
    private int age;
    @OneToOne
    @JoinColumn
    private Aadhar aadhar;
}