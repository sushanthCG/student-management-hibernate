package com.kodnest.MentorProject;
import java.util.*;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.Transaction;
public class UpdateRecord {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//Steps
		
		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		
		Session session = factory.openSession();
		
		Transaction transaction = session.beginTransaction();
		
		mentor m = session.get(mentor.class, sc.nextInt());
		
		if(m != null) {
			m.setName("jaswanth");
			m.setGender("male");
			m.setExperience(3);
			m.setNoofbatches(4);
			m.setEmailid("jaswanth23@gmail.com");
			session.update(m);
		}
		else {
			System.out.println("id not found");
		}
		
		transaction.commit();
		
		factory.close();
		session.close();
		sc.close();
	}

}
