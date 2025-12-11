package repository;

import entity.aadhar.Aadhar;
import entity.person.Person;
import jdk.internal.event.Event;

import static repository.TestSave.em;
import static repository.TestSave.et;

public class TestSaveBiDirectionalAp {

    public static void main(String[] args) {
        Person person = new Person();
        person.setId(105);
        person.setAge(21);
        person.setName("Puravi");
        Aadhar aadhar = new Aadhar();
        aadhar.setAadharId(526543509);
        aadhar.setAddress("kochi");

        //We need to set the connection between person and aadhar object
        person.setAadhar(aadhar);
        aadhar.setPerson(person);
        Event entityTransaction;
        et.begin();
        em.persist(aadhar);
        em.persist(person);
        et.commit();
        System.out.println("success");


    }
}
