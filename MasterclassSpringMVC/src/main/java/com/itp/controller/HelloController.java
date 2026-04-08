package com.itp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.itp.model.Player;

@Controller   //each method of this class will return view name
public class HelloController 
{
	@RequestMapping("/demo")
	public String demo()
	{
		return "test";
	}
	
	@RequestMapping("/demo1")
	public String demo1(Model model)
	{
		String name="Rohit Sharma";
		model.addAttribute("celeb",name);
		return "test";
	}
	
	
	@RequestMapping("/demo2")
	public String demo2(Model model)
	{
		Player p1=new Player(93,"Bumrah",100,1000);
		model.addAttribute("player",p1);
		return "show-player";
	}
	
	@RequestMapping("/ipl")
	public String demo3(Model model)
	{
		Player p1=new Player(18,"Virat",100,9000);
		Player p2=new Player(45,"Rohit",200,15000);
		Player p3=new Player(93,"Bumrah",100,1000);
		
		List<Player> players=new ArrayList();
		players.add(p1);
		players.add(p2);
		players.add(p3);
		model.addAttribute("players",players);
		return "show-all-players";
	}
	
	
	@RequestMapping("/ipl1")
	public String ipl1(ModelMap modelmap)
	{
		Player p1=new Player(18,"Virat",100,9000);
		Player p2=new Player(45,"Rohit",200,15000);
		Player p3=new Player(93,"Bumrah",100,1000);
		Player p4=new Player(33,"Hardik",50,3000);
		
		List<Player> players=new ArrayList();
		players.add(p1);
		players.add(p2);
		players.add(p3);
		players.add(p4);
		modelmap.addAttribute("players",players);
		return "show-all-players";
	}
	
	
	@RequestMapping("/ipl2")
	public ModelAndView ipl2()
	{
		Player p1=new Player(18,"Virat",100,9000);
		Player p2=new Player(45,"Rohit",200,15000);
		Player p3=new Player(93,"Bumrah",100,1000);
		Player p4=new Player(33,"Hardik",50,3000);
		Player p5=new Player(04,"Abhishek",20,300);
		
		List<Player> players=new ArrayList();
		players.add(p1);
		players.add(p2);
		players.add(p3);
		players.add(p4);
		players.add(p5);
		
		ModelAndView mav =new ModelAndView();
		mav.setViewName("show-all-players");
		mav.addObject("players",players);
		return mav;
	}
	
	@RequestMapping("/ipl3")
	public ModelAndView ipl3()
	{
		Player p1=new Player(18,"Virat",100,9000);
		Player p2=new Player(45,"Rohit",200,15000);
		Player p3=new Player(93,"Bumrah",100,1000);
		Player p4=new Player(33,"Hardik",50,3000);
		Player p5=new Player(04,"Abhishek",20,300);
		
		List<Player> players=new ArrayList();
		players.add(p1);
		players.add(p2);
		players.add(p3);
		players.add(p4);
		players.add(p5);
		
		ModelAndView mav =new ModelAndView();
		mav.setViewName("show-all-players");
		mav.addObject("players",players);
		return mav;
		}
	
	@RequestMapping("/addNewPlayer")
	public String addNewPlayer(Model model)
	{
		Player p1=new Player();
		model.addAttribute("player",p1);
		return "add-player-form";
	}
	
	@PostMapping("/savePlayer")
	public String addNewPlayer(@ModelAttribute Player player)
	{
		System.out.println(player.getPname() + " record added");
		return "confirm";
	}
	
	@PostMapping("/savePlayer1")
	public String addNewPlayer1(@ModelAttribute Player player, Model model)
	{
		System.out.println(player.getPname() + " record added");
		model.addAttribute("name", player.getPname());
		return "confirm1";
	}
	
	@RequestMapping("deletePlayer/{jno}")
	public String deletePlayer(@PathVariable int jno)
	{
		System.out.println(jno + " is to be deleted");
		return "test";
	}
}




//  WEB-INF/myviews/    test   .jsp