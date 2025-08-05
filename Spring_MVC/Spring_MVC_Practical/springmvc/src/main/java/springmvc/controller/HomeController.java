package springmvc.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/first")
public class HomeController {
	
	
	@RequestMapping("/home")
	public String home(Model model)
	{
		System.out.println("This is home URL");
		
		model.addAttribute("name","Aniket Phand");
		model.addAttribute("id",111);
		
		List<String> friends = new ArrayList<String>();
		friends.add("Aniket");
		friends.add("Nilam");
		friends.add("Swara");
		
		model.addAttribute("f",friends);
		return "index";
	}
	
	@RequestMapping("/about")
	public String about()
	{
		System.out.println("This is about controller!!");
		//services
		//Dao's
		return "about";
	}
	
	@RequestMapping("/help")
	public ModelAndView help()
	{
		System.out.println("This is help Controller");
		
		//creating model and view object
		ModelAndView modelAndView = new ModelAndView();
		
		//setting the data
		modelAndView.addObject("name","Aniket");
		modelAndView.addObject("rollnumber","12345");
		
		LocalDateTime now = LocalDateTime.now();
		modelAndView.addObject("time",now);
		
		modelAndView.setViewName("help");
		
		List<Integer> list = new ArrayList<Integer>();
		list.add(12);
		list.add(234);
		list.add(543);
		
		modelAndView.addObject("marks",list);
		
		return modelAndView;
	}
}
