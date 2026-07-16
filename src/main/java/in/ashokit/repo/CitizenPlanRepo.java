package in.ashokit.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import in.ashokit.entiry.CitizenPlan;

public interface CitizenPlanRepo extends JpaRepository<CitizenPlan, Integer>,
JpaSpecificationExecutor<CitizenPlan> {
	
	@Query("select distinct(planName) from CitizenPlan")
	public List<String> getPlanNames();
	
	@Query("select distinct(planStatus) from CitizenPlan")
	public List<String> getPlanStatus();
	

}

