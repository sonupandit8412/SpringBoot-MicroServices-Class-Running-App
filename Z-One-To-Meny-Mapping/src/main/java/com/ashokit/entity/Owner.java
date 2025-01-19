package com.ashokit.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "OWNER_DETAILS")
public class Owner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "email")
    private String email;
    
    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL,mappedBy = "ob", orphanRemoval = true)
    private List<Blog> blogList;

	public Owner() {
		super();
	}

	public Owner(int id, String name, String email, List<Blog> blogList) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.blogList = blogList;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public List<Blog> getBlogList() {
		return blogList;
	}

	public void setBlogList(List<Blog> blogList) {
		this.blogList = blogList;
	}

//	@Override
//	public String toString() {
//		return "Owner [id=" + id + ", name=" + name + ", email=" + email + ", blogList=" + blogList + "]";
//	}
    
    
}
















