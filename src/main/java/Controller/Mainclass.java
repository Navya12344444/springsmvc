package Controller;

import jakarta.persistence.*;

public class Mainclass {

    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Student s1 = new Student();
        s1.setS_id(201);
        s1.setS_name("Priya");

        Student s2 = new Student();
        s2.setS_id(202);
        s2.setS_name("Uday");

        Student s3 = new Student();
        s3.setS_id(203);
        s3.setS_name("Manu");

        Trainer t1 = new Trainer();
        t1.setT_id(401);
        t1.setT_name("Sudeep");

        // Mapping
        s1.setT1(t1);
        s2.setT1(t1);
        s3.setT1(t1);

        et.begin();

        em.persist(t1);   
        em.persist(s1);
        em.persist(s2);
        em.persist(s3);

        et.commit();

        System.out.println("Many to one mapped successfully");
    }
}