package com.hp.entity;

import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="List_response")
public class ListResponse {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;
    private String selectedMap;
    
	public ListResponse() {
		super();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public  String  getSelectedMap() {
		return selectedMap;
	}

	public void setSelectedMap( String  selectedMap) {
		this.selectedMap = selectedMap;
	}

	@Override
	public String toString() {
		return "ListResponse [id=" + id + ", userId=" + userId + ", selectedMap=" + selectedMap + "]";
	}
	
}
