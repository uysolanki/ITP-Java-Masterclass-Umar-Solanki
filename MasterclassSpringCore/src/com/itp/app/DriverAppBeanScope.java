package com.itp.app;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.model.Player;

public class DriverAppBeanScope {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("resources/mybeans.xml");
		
		System.out.println("Hi");
		
		
		Player player1=(Player)beanFactory.getBean("p1");
		
		Player player2=(Player)beanFactory.getBean("p1");
		
		Player player3=(Player)beanFactory.getBean("p1");
		
		System.out.println(player1==player3); //true
		

	}

}
