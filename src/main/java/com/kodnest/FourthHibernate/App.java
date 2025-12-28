package com.kodnest.FourthHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {
    	Scanner sc = new Scanner(System.in);
    SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    Session session = factory.openSession();
    Transaction transaction = session.beginTransaction();
    System.out.println("Enter the id of a studnet you want to upodate name and email");
    Student obj = session.get(Student.class, sc.nextInt());
    if(obj!=null) {
    	System.out.println("Enter the new name");
    	String name = sc.next();
    	System.out.println("Enter new email");
    	String email = sc.next();
    	obj.setName(name);
    	obj.setEmail(email);
    	System.out.println("Updated successfully");
    }
    else {
    	System.out.println("Id is not valid");
    }
    transaction.commit();
    session.close();
    factory.close();
    sc.close();
    
    }
}
