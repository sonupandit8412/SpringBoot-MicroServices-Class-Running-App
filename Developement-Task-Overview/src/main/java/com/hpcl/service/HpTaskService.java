package com.hpcl.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hpcl.entity.AddNewTask;
import com.hpcl.entity.AddSubTask;
import com.hpcl.entity.CreateHpTask;
import com.hpcl.repository.AddNewTaskRepo;
import com.hpcl.repository.AddSubTaskRepo;
import com.hpcl.repository.CreateHpTaskRepo;
import com.hpcl.repository.EmployeeDetaisMasterRepo;

@Service
public class HpTaskService {

	@Autowired
	private CreateHpTaskRepo createTaskRepo;
	
	@Autowired
	private AddNewTaskRepo addTaskRepo;
	
	@Autowired
	private AddSubTaskRepo subTaskRepo;
	
	@Autowired
	private EmployeeDetaisMasterRepo masterRepo;
	
	public CreateHpTask saveCreatedTask(CreateHpTask task) {
		
		task.setCreatedeDateTime(LocalDate.now().toString());
		task.setUpdatedDateTime(LocalDateTime.now().toString());
		//task.set
		return createTaskRepo.save(task);
		
	}
	
	public List<CreateHpTask> getCreatedTask(String empId) {
		List<CreateHpTask> findByEmpId = createTaskRepo.findByEmpId(empId);
		return findByEmpId;		 
	}
	
	public CreateHpTask saveNewTask(AddNewTask addNewTask,String createdId,String empId) {
		int baseId = Integer.parseInt(createdId);
		
		addNewTask.setCreatedeDateTime(LocalDate.now().toString());
		addNewTask.setUpdatedDateTime(LocalDateTime.now().toString());
		
		CreateHpTask createHpTask = createTaskRepo.findByUkidAndEmpId(baseId, empId);
		System.out.println("FIND createHpTask : "+createHpTask);
		addNewTask.setPreviousUkid(createHpTask.getUkid());
		addNewTask.setCreateHpEntityTask(createHpTask);
		createHpTask.getAddNewEntityTask().add(addNewTask);
		CreateHpTask save = createTaskRepo.save(createHpTask);
		
 		return save;
	}
	
	public AddNewTask addSubTask(AddSubTask subTask,String refId,String empId) {
		int refrencedId = Integer.parseInt(refId);
		subTask.setAssignee(subTask.getAssignee().substring(0, 8));
		subTask.setAddedDate(LocalDate.now().toString());
		subTask.setUpdatedDate(LocalDateTime.now().toString());
		
		AddNewTask addNewTask = addTaskRepo.findByUkid(refrencedId);/* AndEmpId, empId */
		subTask.setAddNewTask(addNewTask);
		subTask.setProjectName(addNewTask.getProjectName());
		subTask.setPreviusUkid(addNewTask.getUkid());
		
		addNewTask.getAddEntitySubTask().add(subTask);
		AddNewTask save = addTaskRepo.save(addNewTask);
				
		return save;
	}
	
	public List<AddNewTask> getAddedSubTask(String empId) {
		List<AddNewTask> findByEmpId = addTaskRepo.findByEmpId(empId);
		System.out.println(findByEmpId);
		return findByEmpId;		 
	}
	
	//find Board Name for model
	public CreateHpTask getModelData(int ukid,String empId,String bordName) {
		CreateHpTask hpTask = createTaskRepo.findByUkidAndEmpIdAndBordName(ukid, empId, bordName);
		return hpTask;
	}
	
	//find assign name ,id
	public Set<CreateHpTask> getAssign(String empId) {		
		Set<CreateHpTask> hist=new HashSet<>();
		
 			List<AddSubTask> findByEmpId2 = subTaskRepo.findByAssignee(empId);
			
			findByEmpId2.stream().forEach(task->{
		//		System.out.println(task.getProjectName());
				
				List<AddNewTask> findByEmpId = addTaskRepo.findAll();
				findByEmpId.stream().forEach(list->{
					if(list.getProjectName().equalsIgnoreCase(task.getProjectName())) {
		//			System.err.println(task.getAssignee()+" - "+list.getProjectName()+" - "+task.getProjectName());
					list.setProjectName(task.getProjectName())	;					
// 					create.getAddNewEntityTask().add(list);
//					hist.add(create);
					
					List<AddNewTask> list2 = addTaskRepo.findByUkidAndProjectName(task.getPreviusUkid(), task.getProjectName());
					
					list2.stream().forEach(lists->{
						//lists.getAddEntitySubTask().add(task);
							
						Set<CreateHpTask> findByUkid1 = createTaskRepo.findByUkids(lists.getPreviousUkid());
						System.out.println(lists.getPreviousUkid());
						findByUkid1.stream().forEach(findByUkid->{
						CreateHpTask create=new CreateHpTask();
						
						create.setUkid(findByUkid.getUkid());
						create.setBordName(findByUkid.getBordName());
						create.setEmpId(findByUkid.getEmpId());
						create.setFolderName(findByUkid.getFolderName());
						create.setWorkSpaceName(findByUkid.getWorkSpaceName());
						create.setCreatedeDateTime(findByUkid.getCreatedeDateTime());
						create.setUpdatedDateTime(findByUkid.getUpdatedDateTime());
						
						
						create.getAddNewEntityTask().add(lists);
						
						hist.add(create);
						});
					});
					
		//			System.out.println("list2 "+list2);
					
					}
					
				});
			 
		});
			
			
//			List<AddNewTask> assign = addList;		
//			assign.stream().forEach(k->{
//				CreateHpTask create=new CreateHpTask();
//				//create.set
//				System.out.println("K - "+k.getProjectName());
//				create.getAddNewEntityTask().add(k);
//				hist.add(create);
//			});
			
		//	System.err.println("hist "+hist);
			
			return hist;
		
		 
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	//
	public List<AddNewTask> getAllAddedSubTask(String empId) {
		List<AddNewTask> findByEmpId = addTaskRepo.findByEmpId(empId);
		System.out.println(findByEmpId);
		return findByEmpId;		 
	}
	
	public CreateHpTask getById(Integer ukid) {
		System.out.println("Service---");
		 CreateHpTask findById = createTaskRepo.findByUkid(ukid);
 		return findById;
	}
	
    public CreateHpTask saveCreatedTaskList(CreateHpTask task) {
		
		task.setCreatedeDateTime(LocalDate.now().toString());
		task.setUpdatedDateTime(LocalDateTime.now().toString());
		
		return createTaskRepo.save(task);
		
	}
	
}
