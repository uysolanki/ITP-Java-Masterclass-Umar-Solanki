package com.itp.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.itp.config.MyBeans;
import com.itp.model.Car;
import com.itp.model.Engine;
import com.itp.model.Player;

public class DriverAppForJavaBasedBeans {

	public static void main(String[] args) {
		ApplicationContext beanFactory = new AnnotationConfigApplicationContext(MyBeans.class);
		
		
		Engine engine1=(Engine)beanFactory.getBean("e1");
		System.out.println(engine1);
		
		Engine engine2=(Engine)beanFactory.getBean("e2");
		System.out.println(engine2);
		
		
		Car car1=(Car)beanFactory.getBean("c1");
		System.out.println(car1);
		
		Player player1=(Player)beanFactory.getBean(Player.class);
		System.out.println(player1);
	}

}
