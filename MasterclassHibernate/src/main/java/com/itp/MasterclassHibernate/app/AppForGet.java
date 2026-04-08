package com.itp.MasterclassHibernate.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.itp.MasterclassHibernate.entity.Student;

public class AppForGet 
{
    public static void main( String[] args )
    {
       
    	Configuration cfg=new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	SessionFactory factory=cfg.buildSessionFactory();
    	    
    	System.out.println(factory.isClosed());
    	
    	Session session1=factory.openSession();
    	
    	Transaction tx=session1.beginTransaction();		
    	
    	Student student1=session1.get(Student.class,1);	//sql query for select will be shown
    	
    	System.out.println(student1);  //[rno=1, Alice, 78,5]
    	
    	System.out.println("---------------------");
    	
    	Student student2=session1.get(Student.class,1);
    	System.out.println(student2);
    	
    	
    	Student student3=session1.get(Student.class,99);
    	System.out.println(student3);
    	session1.close();
    	factory.close();
    	
    }
}
