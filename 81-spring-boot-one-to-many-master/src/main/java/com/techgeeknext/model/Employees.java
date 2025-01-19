package com.techgeeknext.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import lombok.*;

import java.util.HashSet;
import java.util.Set;

import javax.persistence.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "employees") 
public class Employees {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//, generator = "employees_seq_gen")
//    @SequenceGenerator(name = "employees_seq_gen", sequenceName = "emp_seq")
    private long id;
 
    @Column(name = "name")
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id")
    @JsonBackReference
    private Organization organization;
    
    @OneToMany(mappedBy = "employees", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JsonManagedReference
    private Set<Labor> labor = new HashSet<>();

	public Employees() {
		super();
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Organization getOrganization() {
		return organization;
	}

	public void setOrganization(Organization organization) {
		this.organization = organization;
	}

	public Set<Labor> getLabor() {
		return labor;
	}

	public void setLabor(Set<Labor> labor) {
		this.labor = labor;
	}

	

}
