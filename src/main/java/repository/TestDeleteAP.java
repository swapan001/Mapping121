package repository;

import entity.aadhar.Aadhar;
import entity.person.Person;
import jakarta.persistence.Query;

import java.util.List;

import static repository.TestSave.em;
import static repository.TestSave.et;

public class TestDeleteAP {

    public static void delete(){
        int aadharId=528943202;
        Aadhar a=em.find(Aadhar.class,528943202);
        Person p=a.getPerson();
        et.begin();

        p.setAadhar(null);
        a.setPerson(null);
        em.remove(a);
        em.remove(p);

        et.commit();
        System.out.println("Deleted------");
    }


    public static void del() {
        // Select all Person records with null aadhar
        String jpql = "Select p from Person p where p.aadhar is null";
        Query query = em.createQuery(jpql);
        List<Person> persons = query.getResultList();

        if (persons.isEmpty()) {
            System.out.println("No null-aadhar records found.");
            return;
        }

        et.begin();
        for (Person p : persons) {
            // Ensure the entity is managed
            if (!em.contains(p)) {
                p = em.merge(p);
            }
            em.remove(p);
        }
        et.commit();

        System.out.println("Deleted " + persons.size() + " null-aadhar records");
    }

    public static void main(String[] args) {
        del();

    }
}
