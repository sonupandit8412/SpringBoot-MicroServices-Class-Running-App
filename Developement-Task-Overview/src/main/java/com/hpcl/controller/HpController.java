package com.hpcl.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.hpcl.entity.AddNewTask;
import com.hpcl.entity.AddSubTask;
import com.hpcl.entity.CreateHpTask;
import com.hpcl.entity.EmployeeDetaisMaster;
import com.hpcl.repository.AddNewTaskRepo;
import com.hpcl.repository.CreateHpTaskRepo;
import com.hpcl.repository.EmployeeDetaisMasterRepo;
import com.hpcl.service.HpTaskService;


@Controller
public class HpController {
	
	@Autowired
	private HpTaskService service;
	
	@Autowired
	private CreateHpTaskRepo createTaskRepo;

	
	@Autowired
	private EmployeeDetaisMasterRepo masterRepo;
	
	@GetMapping("/home")
	public String task(Model model,HttpSession session) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		UserDetails userDetails = (UserDetails) authentication.getPrincipal();
		String userid=userDetails.getUsername();
		session.setAttribute("userName", userDetails.getUsername());
		CreateHpTask createdTask=new CreateHpTask();

		model.addAttribute("createdTask", createdTask);

		List<CreateHpTask> getAllTask = service.getCreatedTask(userid);
		
		List<EmployeeDetaisMaster> findAll = masterRepo.findAll();
		model.addAttribute("master", findAll);
     
//		if(getAllTask.isEmpty()) {
//			
//		Set<CreateHpTask> assign = service.getAssign(userid);		
//		System.out.println(assign);
		//getAllTask.add(assign);
		
//		model.addAttribute("folder", assign);
//		
//		}
//		else {
			
		model.addAttribute("folder", getAllTask);
//		}
//		System.out.println(getAllTask);
	  return "home";
	}
	
	
	@GetMapping("/overview")
	public String overview(Model model,HttpSession session) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		UserDetails userDetails = (UserDetails) authentication.getPrincipal();
		String userid=userDetails.getUsername();
		session.setAttribute("userName", userDetails.getUsername());
		CreateHpTask createdTask=new CreateHpTask();

		model.addAttribute("createdTask", createdTask);
		
		List<EmployeeDetaisMaster> findAll = masterRepo.findAll();
		model.addAttribute("master", findAll);
     
		
			
		Set<CreateHpTask> assign = service.getAssign(userid);		
		model.addAttribute("folder", assign);
		
	  return "home";
	}
	
	
	@PostMapping("/saveCreatedTask")
 	public String cteateTask(@ModelAttribute CreateHpTask task,@RequestParam(value="ukidNumber", required = false, defaultValue = "0") Integer ukid) {
		CreateHpTask creatTask=new CreateHpTask();
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		UserDetails userDetails = (UserDetails) authentication.getPrincipal();
		String userid=userDetails.getUsername();
		
		CreateHpTask modelData = createTaskRepo.findByUkidAndEmpId(ukid, userid);
		
		if(modelData !=null) {
			System.out.println("Present...............!!");
			creatTask.setUkid(modelData.getUkid());
			creatTask.setBordName(task.getBordName());
			creatTask.setFolderName(task.getFolderName());
			creatTask.setCreatedeDateTime(modelData.getCreatedeDateTime());
			creatTask.setUpdatedDateTime(LocalDateTime.now().toString());
			creatTask.setEmpId(modelData.getEmpId());
			creatTask.setWorkSpaceName(task.getWorkSpaceName());
			//creatTask.setAddNewEntityTask(modelData.getAddNewEntityTask());
			createTaskRepo.save(creatTask);
			
			return "redirect:/home";
		}
		else {
		task.setEmpId(userid);
		CreateHpTask saveCreatedTask = service.saveCreatedTask(task);
		System.out.println(saveCreatedTask);
		return "redirect:/home";
		}
	}
	
	@PostMapping("/addNewTask")
	public String addTask(@ModelAttribute AddNewTask task,@RequestParam("createdId") String createdId) {
		CreateHpTask creatTask=new CreateHpTask();
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		UserDetails userDetails = (UserDetails) authentication.getPrincipal();
		String userid=userDetails.getUsername();
		
		task.setEmpId(userid);
		System.err.println(createdId);
		CreateHpTask saveSubTask = service.saveNewTask(task,createdId,userid);
		System.out.println("saveSubTask : "+saveSubTask);
		return "redirect:/home";
	}
	
	@PostMapping("/addSubTask")
	public String addCreateSubTask(@ModelAttribute AddSubTask task,@RequestParam("refId") String refId) {
		CreateHpTask creatTask=new CreateHpTask();
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		UserDetails userDetails = (UserDetails) authentication.getPrincipal();
		String userid=userDetails.getUsername();
		
		task.setEmpId(userid);
		AddNewTask addSubTask = service.addSubTask(task, refId, userid);
		System.out.println("SUB TASK : "+addSubTask);
		return "redirect:/home";
	}
	
	@GetMapping("/getBord")
	@ResponseBody
	public CreateHpTask getModelData(@RequestParam("ukid") Integer ukid,@RequestParam("bordName") String bordName) {
		CreateHpTask creatTask=new CreateHpTask();
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		UserDetails userDetails = (UserDetails) authentication.getPrincipal();
		String userid=userDetails.getUsername();
		
		 
//		System.err.println(ukid+" - "+bordName);
		CreateHpTask modelData = service.getModelData(ukid, userid, bordName);
//		System.out.println(modelData);
		return modelData;
	}
	
	@GetMapping("/getAllId")
	@ResponseBody
	public List<String> getMasterId(){
		List<EmployeeDetaisMaster> findAll = masterRepo.findAll();
		
		List<String> list = new ArrayList<>();
		findAll.stream().forEach(master->{
			
			list.add(master.getEmpId()+" ~ "+master.getDataOfJoining());/* +" ~ "+master.getEmpName() */			
		});
		//System.err.println(list);
		return list;
	}
	
	@Autowired
	AddNewTaskRepo addRepo;
	
	
	@GetMapping("/getData1")
	@ResponseBody
	public AddNewTask getAddNewTaskRepo() {
		AddNewTask findByUkid = addRepo.findByUkid(2);
		return findByUkid;
	}
	
	
	
	
	
	
	
	
	
	
	@GetMapping("/assign/{empId}")
	@ResponseBody
	public Set<CreateHpTask> getAssignTask(@PathVariable("empId") String empId){
		System.out.println("empId : "+empId);
		Set<CreateHpTask> assign = service.getAssign(empId);
		return assign;
	}
	
	
	
	@GetMapping("/task/{ukid}")
	@ResponseBody
	public CreateHpTask getTadkById(@PathVariable("ukid") Integer ukid) {
		System.out.println(ukid);
		CreateHpTask byId = service.getById(ukid);
		System.out.println("Task : "+byId);
		return byId;
	}
	
	//----------------------------------------------------------------------------
	
	@PostMapping("/savePost")
	@ResponseBody
 	public CreateHpTask cteateTaskPostman(@RequestBody CreateHpTask task) {
		task.setEmpId("31947260");
		System.out.println("Folder : "+task.getFolderName());
		CreateHpTask saveCreatedTask = service.saveCreatedTask(task);
		System.out.println(saveCreatedTask);
		return saveCreatedTask;
	}
	
//	@GetMapping("/index")
//	public String getIndex() {
//		return "index";
//	}
//	
//	@GetMapping("/get")
//	@ResponseBody
//	public List<CreateHpTask> getAllTaskNow() {
//		List<CreateHpTask> getAllTask = service.getCreatedTask("31947260");
//		return getAllTask;
//	}
//	
	@GetMapping("/index3")
	@ResponseBody
	public List<CreateHpTask> showSpecificPage1(Model model) {
		CreateHpTask forFolder=new CreateHpTask();
		 AddNewTask  addTask=null;
		
 
		List<CreateHpTask> getAllTask = service.getCreatedTask("31947260");
		List<CreateHpTask> getAllTask1=new ArrayList<>();
		getAllTask.stream().forEach(list->{
			forFolder.setUkid(list.getUkid());
			forFolder.setBordName(list.getBordName());
			forFolder.setFolderName(list.getFolderName());
			forFolder.setWorkSpaceName(list.getWorkSpaceName());
			forFolder.setCreatedeDateTime(list.getCreatedeDateTime());
			forFolder.setUpdatedDateTime(list.getUpdatedDateTime());
			forFolder.setEmpId(list.getEmpId());
			
			List<AddNewTask> addedSubTask = service.getAddedSubTask("31947260");
			addedSubTask.stream().forEach(list2->{
				AddNewTask task=new AddNewTask();
				task.setEmpId(list2.getEmpId());
				task.setUkid(list2.getUkid());
				task.setProjectName(list2.getProjectName());
				task.setEndDate(list2.getEndDate());
				task.setFileUpload(list2.getFileUpload());
				task.setObserver(list2.getObserver());
				task.setOwner(list2.getOwner());
				task.setStatus(list2.getStatus());
				task.setStartDate(list2.getStartDate());
				task.setEndDate(list2.getEndDate());
				task.setPriority(list2.getPriority());
				
				//List<AddSubTask> allAddedSubTask = service.getAllAddedSubTask(list2.getEmpId());
								
				forFolder.setAddNewEntityTask(addedSubTask);
				
				
				
			});
			System.err.println(forFolder);
		});
		return getAllTask;
	}
	
	@GetMapping("/under_process")
	public String showSpecificPage2(Model model) {
	  // Add any data for specific page 1
	  return "under_process";
	}
}
