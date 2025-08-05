package springmvc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import springmvc.model.User;
import springmvc.service.UserService;

@Controller
public class ContactController {
	
		@Autowired
		private UserService userService;
	
		@ModelAttribute
		public void commonDataForModel(Model m){
			m.addAttribute("Header","LearnCodeWith Anii!!!");
			m.addAttribute("Desc", "Home for Programmer");
		}
	
		//Method to only display form:
		@RequestMapping("/contact")
		public String showForm(Model m){
			return "contact";
		}
		
		@RequestMapping(path = "/processform",method=RequestMethod.POST)
		public String handleForm(@ModelAttribute User user, Model model)
		{
			System.out.println(user);
			
			//Redirect view..
			if(user.getUsername().isBlank()) {
				return "redirect:/contact";
			}
			
			//process
			int createdUser = this.userService.createUser(user);
			model.addAttribute("msg","User created with id "+createdUser);
			return "success";
		}

/*		
		//handler to /processform
		//when we click on Submit button
		@RequestMapping(path ="/processform",method=RequestMethod.POST)
		public String handleForm(
				@RequestParam("userName") String userName,
				@RequestParam("email") String userEmail,
				@RequestParam("password") String userPassword, Model model)
			
		{
			//View to Controller
//			System.out.println("User email: "+ userEmail);
//			System.out.println("User Name: "+ userName);
//			System.out.println("User Password: "+ userPassword);
			
			//DataProcessing..
			
			//Controller to view
//			model.addAttribute("name",userName);
//			model.addAttribute("email",userEmail);
//			model.addAttribute("password",userPassword);
			
			User user = new User();
			user.setUsername(userName);
			user.setEmail(userEmail);
			user.setPassword(userPassword);
			System.out.println(user);
			
			model.addAttribute("user",user);
			
			return "success";
		}
*/
}
