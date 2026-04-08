package com.itp.model;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.stereotype.Component;

@Component
public class Player// implements InitializingBean,DisposableBean 
{
	
	private int jno;
	private String pname;
	private int mp;
	private int rs;
	
	public Player() {
		System.out.println("Player No Args Contructor called");
	}
	public Player(int jno, String pname, int mp, int rs) {
		this.jno = jno;
		this.pname = pname;
		this.mp = mp;
		this.rs = rs;
		System.out.println("Player All Args Contructor called");
	}
	public int getJno() {
		return jno;
	}
	public void setJno(int jno) {
		this.jno = jno;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public int getMp() {
		return mp;
	}
	public void setMp(int mp) {
		this.mp = mp;
	}
	public int getRs() {
		return rs;
	}
	public void setRs(int rs) {
		this.rs = rs;
	}
	
	@Override
	public String toString() {
		return "Player [jno=" + jno + ", pname=" + pname + ", mp=" + mp + ", rs=" + rs + "]";
	}
	
	
	@PostConstruct
	public void abc()
	{
		System.out.println("Immediately After the constructor using Annotation");
	}
	
	@PreDestroy
	public void xyz()
	{
		System.out.println("Immediately Befroe the Garbage Collection using Annotation");
	}
	
	

}
