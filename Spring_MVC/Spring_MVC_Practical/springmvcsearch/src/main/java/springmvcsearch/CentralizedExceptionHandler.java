package springmvcsearch;

import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
public class CentralizedExceptionHandler {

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
}
