package com.itp.MasterclassHibernate.app;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class HQLDemo 
{
    public static void main( String[] args )
    {
       
    	Configuration cfg=new Configuration();
    	cfg.configure("hibernate.cfg.xml");
    	SessionFactory factory=cfg.buildSessionFactory();
    	    
    	System.out.println(factory.isClosed());
    	
    	Session session1=factory.openSession();
    	
    	Transaction tx=session1.beginTransaction();		
    	
//    	Query q1=session1.createQuery("From Student where rno=2");
//		q1.setCacheable(true);
//		Student s1=(Student)q1.uniqueResult();
//		System.out.println(s1);
    	
//		Query q1=session1.createQuery("From Student where rno= :x");
//		
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter Rno"); //3
//		int rn=sc.nextInt();
//		
//		q1.setParameter("x",rn);
//		Student s1=(Student)q1.uniqueResult();
//		System.out.println(s1);
    	
    	Query q1=session1.createQuery("select rno,sname from Student");
		
    	List<Object[]> students=(List<Object[]>)q1.list();
		for(Object[] student:students)
				{
					System.out.println(student[0] + "" +student[1]);
				}



    	session1.close();
    	factory.close();
    	
    }
}
