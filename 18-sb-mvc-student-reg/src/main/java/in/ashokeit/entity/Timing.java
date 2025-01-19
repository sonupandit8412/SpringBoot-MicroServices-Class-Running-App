package in.ashokeit.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Timing {
	
	@Id
	@Column(name="timing_id")
	private Integer timingId;
	
	@Column(name="timing_name")
	private String timingName;

	public Timing() {
		super();
	}

	public Integer getTimingId() {
		return timingId;
	}

	public void setTimingId(Integer timingId) {
		this.timingId = timingId;
	}

	public String getTimingName() {
		return timingName;
	}

	public void setTimingName(String timingName) {
		this.timingName = timingName;
	}

	@Override
	public String toString() {
		return "Timing [timingId=" + timingId + ", timingName=" + timingName + "]";
	}

	
}
