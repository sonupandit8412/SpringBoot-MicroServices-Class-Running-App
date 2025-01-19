package in.ashokeit.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokeit.entity.Courses;
import in.ashokeit.entity.Gender;
import in.ashokeit.entity.Timing;
import in.ashokeit.repository.CoursesRepository;
import in.ashokeit.repository.GenderRepository;
import in.ashokeit.repository.StudentReposetory;
import in.ashokeit.repository.TimingReposetory;

@Service
public class StudentService {
	
	@Autowired
	private GenderRepository genderRepo;
	
	@Autowired
	private CoursesRepository coursesRepo;
	
	@Autowired
	private TimingReposetory timingRepo;
	
	

	public List<String> getGender(){
		List<Gender> findAll=genderRepo.findAll();
		System.out.println(findAll);
		List<String> genders=new ArrayList<>();
		
		findAll.forEach(gender->{
			genders.add(gender.getGender_name());
		});
		System.out.println(genders);
		return genders;
	}
	
	public List<String> getCourses(){
		List<Courses> findAll=coursesRepo.findAll();
		
		System.out.println("Courses : "+findAll);
		
		List<String> courses=new ArrayList<>();
		findAll.forEach(course->{
			courses.add(course.getCourseName());
		});
		System.out.println("Courses2 : "+courses);
		return courses;
	}
	
	public List<String> getTimes(){
		List<Timing> findAll=timingRepo.findAll();
		
		List<String> times=new ArrayList<>();
		findAll.forEach(time->{
			times.add(time.getTimingName());
		});
		return times;
	}
}



















