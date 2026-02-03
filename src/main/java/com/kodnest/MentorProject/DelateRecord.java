package com.kodnest.MentorProject;
import java.util.*;
import org.hibernate.SessionFactory;
import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.Transaction;
public class DelateRecord {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);	
		
		// steps
		
		SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("enter the id ");
		mentor m = session.get(mentor.class, sc.nextInt());
		if(m != null) 
		{
			session.delete(m);
		}
		else 
		{
		System.out.println("Id not found");
		}
	    transaction.commit();
	    factory.close();
	    session.close();
	    sc.close();
	}

}
