package repository;

import entity.aadhar.Aadhar;
import entity.person.Person;

import static repository.TestSave.em;

public class TestFindAP {
    public static void main(String[] args) {
        Aadhar aadhar=em.find(Aadhar.class,524543212L);
        Person person=aadhar.getPerson();
        System.out.println(person);
        System.out.println("Success");
    }
}
