package Controller;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class onetomany {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
//	Student s1=new Student();
//	s1.setId(101);
//	s1.setName("Ravi");
//	
//	Student s2=new Student();
//	s2.setId(102);
//	s2.setName("Guru");
//	
//	Student s3=new Student();
//	s3.setId(103);
//	s3.setName("Laxman");
	
	Student s4=new Student();
	s4.setId(104);
	s4.setName("Laxman");
	
	List<Student> std=new ArrayList<Student>();
//	std.add(s1);
//	std.add(s2);
//	std.add(s3);
	
	Trainer t1=new Trainer();
	t1.setId(201);
	t1.setName("Prajwal");
	t1.setStd(std);
	
	et.begin();
//	em.persist(s1);
//	em.persist(s2);
//	em.persist(s3);
	em.persist(s4);
	em.persist(t1);
	et.commit();
	
	System.out.println("Data Inserted....");
	
}
}
