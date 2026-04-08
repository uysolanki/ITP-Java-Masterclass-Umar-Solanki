package com.itp.MasterclassHibernate.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.itp.MasterclassHibernate.entity.ChiefMinister;
import com.itp.MasterclassHibernate.entity.State;

public class AppForCascadeTypeDemo 
{
    public static void main( String[] args )
    {
       
    	Configuration cfg=new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	SessionFactory factory=cfg.buildSessionFactory();
    	    
    	System.out.println(factory.isClosed());
    	
    	Session session1=factory.openSession();
    	
    	Transaction tx=session1.beginTransaction();		//DML queries
    	
    	State state1=session1.get(State.class,1);
    	session1.remove(state1);
    	tx.commit();
    	
    	session1.close();
    	factory.close();
    	
    }
}
