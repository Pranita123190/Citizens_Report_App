package in.ashokit.service;

import java.util.List;

import in.ashokit.binding.SearchCriteria;
import in.ashokit.entiry.CitizenPlan;
import jakarta.servlet.http.HttpServletResponse;

public interface CitizenPlanService {
	
	public List<String> getPlanName();
	
	public List<String> getPlanStatus();
	
	public List<CitizenPlan>searchCitizens(SearchCriteria criteriaa);
	
	public void generateExcel (HttpServletResponse response);
	
	public  void genratePdf(HttpServletResponse response);

	List<CitizenPlan> getCitizenInfo(SearchCriteria criteriaa);

}
