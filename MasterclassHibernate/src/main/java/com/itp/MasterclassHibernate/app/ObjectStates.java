package com.itp.MasterclassHibernate.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.itp.MasterclassHibernate.entity.Student;

public class ObjectStates 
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
    	s1.setPer(68.5);
    	s1.setSname("Surya");
    	
    	session1.save(s1);
    	tx.commit();
    	
    	s1.setSname("Shubman");
    	tx.commit();
    	
    	session1.close();
    	factory.close();
    	
    }
}
