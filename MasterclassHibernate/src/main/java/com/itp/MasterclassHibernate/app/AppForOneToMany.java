package com.itp.MasterclassHibernate.app;

import java.util.Arrays;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.itp.MasterclassHibernate.entity.Dept;
import com.itp.MasterclassHibernate.entity.Employee;

public class AppForOneToMany 
{
    public static void main( String[] args )
    {
       
    	Configuration cfg=new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	SessionFactory factory=cfg.buildSessionFactory();
    	    
    	System.out.println(factory.isClosed());
    	
    	Session session1=factory.openSession();
    	
    	Transaction tx=session1.beginTransaction();		//DML queries
    	
    	Employee e1=Employee.builder()
    			.ename("Alice")
    			.sal(800.0)
    			.build();
    		
    	Employee e2=Employee.builder()
    			.ename("Ben")
    			.sal(900.0)
    			.build();
    			
    	
    	Employee e3=Employee.builder()
    			.ename("Chris")
    			.sal(1000.0)
    			.build();
 
    	
    	Employee e4=Employee.builder()
    			.ename("David")
    			.sal(1100.0)
    			.build();
    		
    	Dept d1=Dept.builder()
    			.dname("IT")
    			.city("Pune")
    			.build();
    	
    	Dept d2=Dept.builder()
    			.dname("Sales")
    			.city("Delhi")
    			.build();

    	d1.setEmployees(Arrays.asList(e1,e2));
    	d2.setEmployees(Arrays.asList(e3,e4));
    
    	session1.save(d1);
    	session1.save(d2);

    	
    	tx.commit();
    	
    	session1.close();
    	factory.close();
    	
    }
}
