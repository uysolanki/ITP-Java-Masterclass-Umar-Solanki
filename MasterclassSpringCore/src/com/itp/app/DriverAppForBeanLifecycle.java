package com.itp.app;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.model.Player;

public class DriverAppForBeanLifecycle {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("resources/mybeans.xml");
		
		Player player1=beanFactory.getBean("p1", Player.class);		
		player1=null;
		System.gc();
		beanFactory.registerShutdownHook();

	}

}
