package com.itp.MasterclassHibernate.app;

import java.util.Arrays;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.itp.MasterclassHibernate.entity.Dept;
import com.itp.MasterclassHibernate.entity.Employee;

public class AppForFetchType 
{
    public static void main( String[] args )
    {
       
    	Configuration cfg=new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	SessionFactory factory=cfg.buildSessionFactory();
    	    
    	System.out.println(factory.isClosed());
    	
    	Session session1=factory.openSession();
    	
    	Transaction tx=session1.beginTransaction();		//DML queries
    	
    	Dept dept1=session1.get(Dept.class, 1);			//select query only for parent class
    	for(Employee emp:dept1.getEmployees())			//seperate query for child
    	{
    		System.out.println(emp.getEname());
    	}
    	session1.close();
    	factory.close();
    	
    }
}
