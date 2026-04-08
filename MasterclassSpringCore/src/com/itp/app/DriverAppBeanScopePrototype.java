package com.itp.app;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.model.Player;

public class DriverAppBeanScopePrototype {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("resources/mybeans.xml");
		
		System.out.println("Hi");
		
		Player player1=(Player)beanFactory.getBean("p2");
		
		Player player2=(Player)beanFactory.getBean("p2");
		
		System.out.println(player1==player2);  //false
		
		System.out.println(player1);
		System.out.println(player2);

	}

}
