package com.itp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import com.itp.model.Car;
import com.itp.model.Engine;
import com.itp.model.Gear;

@Configuration
@ComponentScan(basePackages = "com.itp.model")
public class MyBeans {

	@Bean(name = "e1", initMethod = "enginit", destroyMethod = "engdestroy")
	@Scope("prototype")
	public Engine getEngineUsingConstructor()
	{
		Engine e1=new Engine(1000, 10, "EV", "BYD");
		return e1;
	}
	
	@Bean(name = "e2")
	@Scope("prototype")
	public Engine getEngineUsingSetter()
	{
		Engine e1=new Engine();
		e1.setEngineCC(2000);
		e1.setEngineLiter(20);
		e1.setEngineMfg("Honda");
		e1.setEngineType("Petrol");
		return e1;
	}
	
	@Bean(name = "g1")
	@Scope("prototype")
	public Gear getGearUsingConstructor()
	{
		Gear g1=new Gear(6, "Manual", "Tata");
		return g1;
	}
	
	@Bean(name = "g2")
	@Scope("prototype")
	public Gear getGearUsingSetter()
	{
		Gear g1=new Gear();
		g1.setGearLever(12);
		g1.setGearMfg("Mahindra");
		g1.setGearType("Manual");
		return g1;
	}
	
	@Bean(name = "c1")
	@Scope("prototype")
	public Car getCarUsingSetter()
	{
		Car c1=new Car();
		c1.setColor("Red");
		c1.setMfgName("Honda");
		c1.setModelName("City");
		c1.setPrice(300.0);
		return c1;
	}
}
