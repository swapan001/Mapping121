package repository;

import entity.car.Car;
import entity.engine.Engine;

import static repository.TestSave.em;
import static repository.TestSave.et;

public class TestDelete {
    public static void main(String[] args) {

        //get associate engine object and delete only engine
        Car car= em.find(Car.class,2);
        if(car != null){
            if(car.getEngine() != null){
                Engine engine=car.getEngine();
                car.setEngine(null);
                et.begin();
                em.merge(car);
                em.remove(engine);
                et.commit();
                System.out.println("Success");
            }else {
                System.out.println("Failed cause engine is not associated");
            }



        }else {
            System.out.println("Failed cause car id not found");
        }






    }
}
