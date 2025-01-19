package in.ashokeit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokeit.entity.InsurencePlan;
import in.ashokeit.reposetory.InsurenceRepository;

@Service
public class InsurenceService {
	
	@Autowired
	private InsurenceRepository planRepo;
	
	public void savePlan() {
		InsurencePlan plan=new InsurencePlan();
		plan.setPlanName("SNAP");
		plan.setPlanStatus("Approved");
		planRepo.save(plan);
	}

}
