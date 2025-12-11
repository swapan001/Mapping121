package repository;

import entity.aadhar.Aadhar;
import entity.person.Person;
import jakarta.persistence.Query;

import static repository.TestSave.em;

public class TestFindApDy {
  /*
    public static Person findByName(String name){
        String jpql= "select p from Person p where p.name=:name";
        Query query=em.createQuery(jpql);
        query.setParameter("name",name);
        return (Person) query.getSingleResult();
    }

   */

    public static Aadhar findByName(String name){
        String jpql= "select a from Aadhar a where a.person.name=:name";
        Query query=em.createQuery(jpql);
        query.setParameter("name",name);
        return (Aadhar) query.getSingleResult();
    }

    public static Person findByAadhar(int aadharNo){
        String jpql= "select p from Person p  where p.aadhar.aadharId=:aadhar_no";
        Query query=em.createQuery(jpql);
        query.setParameter("aadhar_no",aadharNo);
        return (Person) query.getSingleResult();
    }

    public static void main(String[] args) {
        String name="Rahul";
        System.out.println(findByName(name));
        int aadharNo=528943202;
        System.out.println(findByAadhar(aadharNo));
    }
}
