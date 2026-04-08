package com.itp.MasterclassHibernate.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.itp.MasterclassHibernate.entity.ChiefMinister;
import com.itp.MasterclassHibernate.entity.State;

public class AppForOneToOne 
{
    public static void main( String[] args )
    {
       
    	Configuration cfg=new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	SessionFactory factory=cfg.buildSessionFactory();
    	    
    	System.out.println(factory.isClosed());
    	
    	Session session1=factory.openSession();
    	
    	Transaction tx=session1.beginTransaction();		//DML queries
    	
    	ChiefMinister cm1=new ChiefMinister();
    	cm1.setAge(55);
    	cm1.setCmName("Fadnavis");
    	
    	ChiefMinister cm2=new ChiefMinister();
    	cm2.setAge(60);
    	cm2.setCmName("Sharma");
    	
    	State state1=new State();
    	state1.setCapital("Mumbai");
    	state1.setSname("Maharashtra");
    	state1.setChiefMinister(cm1);
    	
    	State state2=new State();
    	state2.setCapital("Jaipur");
    	state2.setSname("Rajasthan");
    	state2.setChiefMinister(cm2);
    	
    	session1.save(state1);
    	session1.save(state2);
    	
    	tx.commit();
    	
    	session1.close();
    	factory.close();
    	
    }
}
