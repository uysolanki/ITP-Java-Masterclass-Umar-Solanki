package com.itp.MasterclassHibernate.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.itp.MasterclassHibernate.entity.Student;

public class AppForSave 
{
    public static void main( String[] args )
    {
       
    	Configuration cfg=new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	SessionFactory factory=cfg.buildSessionFactory();
    	    
    	System.out.println(factory.isClosed());
    	
    	Session session1=factory.openSession();
    	
    	Transaction tx=session1.beginTransaction();		//DML queries
    	
    	Student s1=new Student();
    	s1.setPer(78.5);
    	s1.setSname("Alice");
    	
    	Student s2=new Student();
    	s2.setPer(88.5);
    	s2.setSname("Ben");
    	
    	Student s3=new Student();
    	s3.setPer(98.5);
    	s3.setSname("Chris");
    	
    	
    	session1.save(s1);
    	session1.save(s2);
    	session1.save(s3);
    	tx.commit();
    	
    	System.out.println("record inserted into database");
    	session1.close();
    	factory.close();
    	
    }
}
