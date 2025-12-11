package repository;

import entity.car.Car;
import entity.engine.Engine;
import jakarta.persistence.Query;

//import javax.persistence.Query;


import static repository.TestSave.em;
import static repository.TestSave.et;

public class TestUpdate {
    public static void main(String[] args) {
        //update car engine whose not assigned.
        int carId=5;
        Query query=em.createQuery("select c from Car c where c.carId=:carId");
        query.setParameter("carId",carId);

        Car car= (Car) query.getSingleResult();
       // System.out.println("hii");
        if(car != null){
            car.setEngine(new Engine(106,90));
            et.begin();
            em.merge(car);
            et.commit();
            System.out.println("Success");
        }else {
            System.out.println("Car not found");
        }


   }
}
