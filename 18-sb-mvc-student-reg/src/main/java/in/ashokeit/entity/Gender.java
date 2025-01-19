package in.ashokeit.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Gender {
	
	@Id
	@Column(name="gender_id")
	private Integer gender_id;
	
	@Column(name="gender_name")
	private String gender_name;

	public Gender() {
		super();
	}

	public Integer getGender_id() {
		return gender_id;
	}

	public void setGender_id(Integer gender_id) {
		this.gender_id = gender_id;
	}

	public String getGender_name() {
		return gender_name;
	}

	public void setGender_name(String gender_name) {
		this.gender_name = gender_name;
	}

	

}
