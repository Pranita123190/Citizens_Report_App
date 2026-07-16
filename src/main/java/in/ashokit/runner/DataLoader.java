package in.ashokit.runner;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import in.ashokit.entiry.CitizenPlan;
import in.ashokit.repo.CitizenPlanRepo;

@Component
public class DataLoader implements ApplicationRunner{
	
	@Autowired
	private CitizenPlanRepo repo;

	@Override
	public void run(ApplicationArguments args) throws Exception {
		
		repo.deleteAll();
		
		CitizenPlan p1=new CitizenPlan("john", "john@in.com",12341L, 987651L, "Male","Cash","Approve",LocalDate.now(), LocalDate.now().plusMonths(6));
		
		CitizenPlan p2=new CitizenPlan("smith", "smith@in.com",12441L, 987752L, "Male","Cash","Denied", null,null);
		
		CitizenPlan p3=new CitizenPlan("cathy", "cathy@in.com",12542L, 987856L, "Fe-Male","Food","Approved",LocalDate.now(), LocalDate.now().plusMonths(6));
		
		CitizenPlan p4=new CitizenPlan("panu", "panu@in.com",12444L, 989952L, "Fe-Male","Food","Denied", null,null);
		
		CitizenPlan p5=new CitizenPlan("johny", "johny@in.com",12641L, 989651L, "Male","Medical","Approve",LocalDate.now(), LocalDate.now().plusMonths(6));
	
		CitizenPlan p6=new CitizenPlan("Any", "Any@in.com",12499L, 989952L, "Fe-Male","Food","Denied", null,null);
		
		
		List<CitizenPlan> records=Arrays.asList(p1,p2,p3,p4,p5,p6);
		
		repo.saveAll(records);
		
	}

}
