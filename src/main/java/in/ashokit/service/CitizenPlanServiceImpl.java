package in.ashokit.service;

import java.io.IOException;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import in.ashokit.binding.SearchCriteria;
import in.ashokit.entiry.CitizenPlan;
import in.ashokit.repo.CitizenPlanRepo;
import io.micrometer.common.util.StringUtils;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class CitizenPlanServiceImpl implements CitizenPlanService {
	@Autowired
	 private CitizenPlanRepo  repo;

	@Override
	public List<String> getPlanName() {
		
		return repo.getPlanNames();
	}

	@Override
	public List<String> getPlanStatus() {
		// TODO Auto-generated method stub
		return repo.getPlanStatus();
	}

	@Override
	public List<CitizenPlan> getCitizenInfo(SearchCriteria criteriaa) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void generateExcel(HttpServletResponse response) {
		List<CitizenPlan>records=repo.findAll();
		
		//create workbook
		HSSFWorkbook workbook=new HSSFWorkbook();
		HSSFSheet sheet=workbook.createSheet("Data");
		HSSFRow headerRow=sheet.createRow(0);
		
		// set data for header row cells
		
		headerRow.createCell(0).setCellValue("Name");
		headerRow.createCell(1).setCellValue("Email");
		headerRow.createCell(2).setCellValue("Gender");
		headerRow.createCell(3).setCellValue("SSN");
		headerRow.createCell(4).setCellValue("Plan Name");
		headerRow.createCell(5).setCellValue("Plan Status");
		
		int rowIndex=1;
		for(CitizenPlan record:records) {
			HSSFRow dataRow=sheet.createRow(rowIndex);
			
			dataRow.createCell(0).setCellValue(record.getName());
			dataRow.createCell(1).setCellValue(record.getEmail());
			dataRow.createCell(2).setCellValue(record.getGender());
			dataRow.createCell(3).setCellValue(record.getSsn());
			dataRow.createCell(4).setCellValue(record.getPlanName());
			dataRow.createCell(5).setCellValue(record.getPlanStatus());
			
			rowIndex ++;
		}
		
		try {
			ServletOutputStream outputStream=response.getOutputStream();
			workbook.write(outputStream);
			workbook.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void genratePdf(HttpServletResponse response) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<CitizenPlan> searchCitizens(SearchCriteria criteria) {
		CitizenPlan entity=new CitizenPlan();
		
		if(StringUtils.isNotBlank(criteria.getPlanName())) {
			entity.setPlanName(criteria.getPlanName());
		}
		if(StringUtils.isNotBlank(criteria.getPlanStatus())) {
			entity.setPlanStatus(criteria.getPlanStatus());
		}
		if(StringUtils.isNotBlank(criteria.getGender())) {
			entity.setGender(criteria.getGender());
		}
		if(null!=criteria.getPlanstartDate()){
			entity.setPlanStartDate(criteria.getPlanstartDate());
			
		}
		if(null!=criteria.getPlanEndDate()){
			entity.setPlanEndDate(criteria.getPlanEndDate());
			
		}
		//QBE
		Example<CitizenPlan> example=Example.of(entity);
		// TODO Auto-generated method stub
		return repo.findAll(example);
	}

}
