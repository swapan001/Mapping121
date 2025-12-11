package entity.car;
import  jakarta.persistence.*;
import entity.engine.Engine;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//import javax.persistence.CascadeType;
//import javax.persistence.Entity;
//import javax.persistence.Id;
//import javax.persistence.OneToOne;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Car {
    @Id
    private int carId;
    private String brand;
    @OneToOne(cascade = CascadeType.PERSIST)

    private Engine engine;
}
