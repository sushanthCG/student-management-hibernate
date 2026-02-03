package com.kodnest.MentorProject;
import java.util.*;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.Transaction;
public class InsertRecord {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter name and gender ,subject ,phonenumber,emailid ,experience,qualification,noofbatches,address,maritalstatus");
		mentor m = new mentor(sc.next(),sc.next(),sc.next(),sc.next(),sc.next(),sc.nextInt(),sc.next(),sc.nextInt(),sc.next(),sc.next());
		
		//Steps
		
		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		
		Session session = factory.openSession();
		
		Transaction transaction = session.beginTransaction();
		
		session.persist(m);
		
		transaction.commit();
		
		factory.close();
		session.close();
		sc.close();
	}

}
