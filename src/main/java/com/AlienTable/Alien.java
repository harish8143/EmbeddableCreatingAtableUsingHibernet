package com.AlienTable;

import com.Embeddable.embedded;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class Alien {
	@Id
	private int Id;
	private embedded Name;
	public Alien() {
		
	}
	public Alien(int id, embedded name) {
		super();
		Id = id;
		Name = name;
	}
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
	}
	public embedded getName() {
		return Name;
	}
	public void setName(embedded name) {
		Name = name;
	}
	@Override
	public String toString() {
		return "Alien [Id=" + Id + ", Name=" + Name + "]";
	}
	
	
	
	

}
