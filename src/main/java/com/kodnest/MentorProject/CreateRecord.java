package com.kodnest.MentorProject;
import java.util.*;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.Transaction;
public class CreateRecord {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		mentor m = new mentor("Ravi", "Male","Java", "98765432109", "ravi@gmail.com",5, "B.Tech",3,"Bangalore", "Single"
			);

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
