package repository;

import jakarta.persistence.Query;

import static repository.TestSave.em;
import static repository.TestSave.et;

public class TestUpdateAPDy {
    public static void main(String[] args) {
        String jpql = "update Aadhar a set a.address = :new_address " + "where a.person.name = :person_name";

        Query query = em.createQuery(jpql);
        et.begin();
        query.setParameter("new_address", "Chennai");
        query.setParameter("person_name", "Rahul");

        int updated = query.executeUpdate(); // returns number of rows affected

        et.commit();

        System.out.println("Updated rows: " + updated);

        // Clear persistence context because bulk updates bypass it
        em.clear();


    }
}
