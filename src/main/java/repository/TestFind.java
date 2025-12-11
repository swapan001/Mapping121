package repository;

import entity.car.Car;
import entity.engine.Engine;
import org.w3c.dom.ls.LSOutput;

//import javax.persistence.Query;
import jakarta.persistence.Query;

import java.util.List;

import static repository.TestSave.em;
import static repository.TestSave.et;

/*
*
* This program we  will create logic to find car
* After  getting car object we will get the engine object from car
*
**/
public class TestFind {
    public static List<Car> allRecord(){
        String jpql="select c from Car c";
        Query query=em.createQuery(jpql);
        List<Car>  carList=  query.getResultList();
        return carList;
    }
    public static void main(String[] args) {
        int id=11;
        Car car=TestSave.em.find(Car.class,id);
        System.out.println(car);
        if(car != null){
            Engine engine=car.getEngine();
            System.out.println(engine);
        }
/*

        Query query=em.createQuery("select c from Car c where c.engine=null");
        Car car1= (Car) query.getSingleResult();
        if(car1.getEngine()==null){
            car1.setEngine(new Engine(106,90));
            et.begin();
            em.merge(car1);
            et.commit();

        }

        System.out.println("Success");
*/
    }

}


//need to update this