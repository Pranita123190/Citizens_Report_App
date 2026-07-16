package in.ashokit.binding;
import java.time.*;

import org.springframework.format.annotation.DateTimeFormat;

public class SearchCriteria {

	@Override
	public String toString() {
		return "SearchCriteria [planName=" + planName + ", planStatus=" + planStatus + ", gender=" + gender
				+ ", planstartDate=" + planstartDate + ", planEndDate=" + planEndDate + "]";
	}

	private String planName;
	
	public String getPlanName() {
		return planName;
	}

	public void setPlanName(String planName) {
		this.planName = planName;
	}

	public String getPlanStatus() {
		return planStatus;
	}

	public void setPlanStatus(String planStatus) {
		this.planStatus = planStatus;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public LocalDate getPlanstartDate() {
		return planstartDate;
	}

	public void setPlanstartDate(LocalDate planstartDate) {
		this.planstartDate = planstartDate;
	}

	public LocalDate getPlanEndDate() {
		return planEndDate;
	}

	public void setPlanEndDate(LocalDate planEndDate) {
		this.planEndDate = planEndDate;
	}

	private String planStatus;
	
	private String gender;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate planstartDate;

	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate planEndDate;
	

}
