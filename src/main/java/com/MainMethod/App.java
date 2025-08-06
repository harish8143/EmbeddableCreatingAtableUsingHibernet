package com.MainMethod;

import org.hibernate.Session;
import org.hibernate.cfg.Configuration;

import com.AlienTable.Alien;
import com.Embeddable.embedded;


public class App {
	public static void main (String[]args) {
		Configuration config =new Configuration();
		config.configure();
		System.out.println("Configuration Sucessfully Completed");
		config.addAnnotatedClass(Alien.class);
		config.addAnnotatedClass(embedded.class);
		System.out.println("Anotated class sucessfully added...");
		embedded e=new embedded();
		e.setColor("green");
		e.setFName("Harish");
		e.setLName("Patel");
		
		Alien a=new Alien();
		a.setId(1);
		a.setName(e);
		
		
		Session session =config.buildSessionFactory().openSession();
		session.beginTransaction();
		session.save(a);
		
		session.getTransaction().commit();
		session.close();
		
	}

}
