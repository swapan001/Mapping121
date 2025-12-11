package repository;

import entity.car.Car;
import entity.engine.Engine;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;


public class TestSave {
    static EntityManagerFactory emf = Persistence.createEntityManagerFactory("hibernateMapping121");
    static EntityManager em = emf.createEntityManager();
    static EntityTransaction et = em.getTransaction();

    public static void main(String[] args) {
        Car car=new Car(11,"TATA",null);
       // Engine engine=new Engine(102,75.0);

        car.setEngine(new Engine(110,85));
        et.begin();
        em.persist(car);
        et.commit();
        System.out.println("Success");

    }

}
