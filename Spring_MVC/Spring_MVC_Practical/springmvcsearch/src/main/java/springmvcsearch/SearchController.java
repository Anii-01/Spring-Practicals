package springmvcsearch;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class SearchController {
	
	//@PathVariable :-
	
//	@RequestMapping("/user/{userId}")
//	public String getUserDetails(@PathVariable("userId") int userId)
//	{
//		System.out.println(userId);
//		return "home";
//	}
	
	@RequestMapping("/user/{userId}/{userName}")
	public String getUserDetails(@PathVariable("userId") int userId, @PathVariable("userName") String userName)
	{
		System.out.println(userId);
		
		//for exception handling code-
		Integer.parseInt(userName);
		
		System.out.println(userName);
		return "home";
	}
	
	@RequestMapping("/home")
	public String home()
	{
		System.out.println("going to home view...");
		
		//code for Exception handling
		String str = null;
		System.out.println(str.length());
		
		return "home";
	}
	
	@RequestMapping("/search")
	public RedirectView search(@RequestParam("querybox")String query)
	{
		String url = "https://www.google.com/search?q="+query;
		RedirectView redirectView = new RedirectView();
		redirectView.setUrl(url);
		return redirectView;
	}
	
	
//Handling Exceptions in our spring MVC:-
	
	/*
	@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
	@ExceptionHandler(value = NullPointerException.class)
	public String nullExceptionHandler(Model m)
	{
		m.addAttribute("msg","Null Pointer Exception has occured!!");
		return "null_page";
	}
	
	
	@ExceptionHandler(NumberFormatException.class)
	public String numberFormatExceptionHandler(Model m)
	{
		m.addAttribute("msg","Number Format Exception occured!!");
		return "null_page";
	}
	
	//Generic Exception Handler
	
	@ExceptionHandler(value = Exception.class)
	public String genericExceptionHandler(Model m)
	{
		m.addAttribute("msg", "Exception has occured!!");
		return "null_page";
	}
	*/
}
