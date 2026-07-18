package in.ashokit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import in.ashokit.binding.SearchCriteria;
import in.ashokit.entiry.CitizenPlan;
import in.ashokit.service.CitizenPlanService;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class CitizenPlanController {
	
	@Autowired
	private CitizenPlanService service;
	
	
	@GetMapping("/")
	public String index(Model model) {
	
		formInit(model);
		
		model.addAttribute("search", new SearchCriteria());                         // form binding 
		
		return "index";
	}

	private void formInit(Model model) {
		List<String> planNames=service.getPlanName();          //to avoid multiple 
		List<String>planStatus=service.getPlanStatus();
		
		model.addAttribute("planNames",planNames);                                //send data to the controller by useing model object
		model.addAttribute("planStatus",planStatus);
	}
	
	@PostMapping("/filter-data")
	public String handleSearchBtn(@ModelAttribute("search") SearchCriteria criteria, Model model) {

	    System.out.println("******** Controller Hit ********");
	    System.out.println(criteria);
	    
	    List<CitizenPlan> citizensInfo=service.searchCitizens(criteria);
	    model.addAttribute("citizens", citizensInfo);
	    
 
      formInit(model);
	    return "index";
	}
	
	@GetMapping("/excel")
	public void downloadExcel(HttpServletResponse response) throws Exception {
		response.setContentType("application/octet-stream");
		
		String headerKey="Content-Disposition";
		String headerValue="attchment;filename=data.xls";
		
		response.addHeader(headerKey, headerValue);
		service.generateExcel(response);
		
	}
	
	@GetMapping("/pdf")
	public void downloadpdf(HttpServletResponse response)throws Exception 
	{
		response.setContentType("application/octet-stream");
		
		String headerKey="Content-Disposition";
		String headerValue="attchment;filename=data.pdf";
		
		response.addHeader(headerKey, headerValue);
		
		service.generatePdf(response);
		
	
	
		
	}
}