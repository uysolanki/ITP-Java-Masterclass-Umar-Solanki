package com.itp.MasterclassHibernate.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.itp.MasterclassHibernate.entity.Student;

public class AppForSecondLevelCache 
{
    public static void main( String[] args )
    {
       
    	Configuration cfg=new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	SessionFactory factory=cfg.buildSessionFactory();
    	    
    	
    	Session session1=factory.openSession();
    	Session session2=factory.openSession();
    	
    	Transaction tx=session1.beginTransaction();		
    	
    	Student s1=new Student();
    	s1.setPer(98.9);
    	s1.setSname("Rishab");
    	
    	session1.save(s1);
    	tx.commit();
    	
    	Student student=session2.get(Student.class, 5);
    	System.out.println(student);
    	session1.close();
    	factory.close();
    	
    }
}
