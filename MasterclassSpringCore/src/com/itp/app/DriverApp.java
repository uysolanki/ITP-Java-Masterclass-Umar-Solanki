package com.itp.app;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.model.Car;
import com.itp.model.Engine;
import com.itp.model.Gear;

public class DriverApp {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("resources/mybeans.xml");
		
		Engine engine1=(Engine)beanFactory.getBean("e1");
		System.out.println(engine1);
		
		Engine engine2=(Engine)beanFactory.getBean("e2");
		System.out.println(engine2);
		
		Gear gear1=(Gear)beanFactory.getBean("g1");
		System.out.println(gear1);
		
		Gear gear2=(Gear)beanFactory.getBean("g2");
		System.out.println(gear2);
		
		Car car1=(Car)beanFactory.getBean("c1");
		System.out.println(car1);
		
		Car car2=(Car)beanFactory.getBean("c2");
		System.out.println(car2);
		
		

	}

}
