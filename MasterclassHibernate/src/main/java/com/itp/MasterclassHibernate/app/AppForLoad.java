package com.itp.MasterclassHibernate.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.itp.MasterclassHibernate.entity.Student;

public class AppForLoad 
{
    public static void main( String[] args )
    {
       
    	Configuration cfg=new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	SessionFactory factory=cfg.buildSessionFactory();
    	    
    	System.out.println(factory.isClosed());
    	
    	Session session1=factory.openSession();
    	
//    	Transaction tx=session1.beginTransaction();		//DML queries
//    	
    	
    	System.out.println("11 am");
    	Student student1=session1.load(Student.class, 1);  //DB query no
    	
    	System.out.println("11:30 am");						//DB query no
    	System.out.println(student1.getRno());
    	
    	System.out.println("12 noon");						//DB Query
    	System.out.println(student1.getSname());
    	
    	session1.close();
    	factory.close();
    	
    }
}
