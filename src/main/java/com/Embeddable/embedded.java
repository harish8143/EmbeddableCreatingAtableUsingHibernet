package com.Embeddable;

import jakarta.persistence.Embeddable;

@Embeddable
public class embedded {
	private String color;
	private String FName;
	private String LName;
	
	public embedded() {
		
	}
	public embedded(String color, String fName, String lName) {
	
		this.color = color;
		FName = fName;
		LName = lName;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public String getFName() {
		return FName;
	}
	public void setFName(String fName) {
		FName = fName;
	}
	public String getLName() {
		return LName;
	}
	public void setLName(String lName) {
		LName = lName;
	}
	@Override
	public String toString() {
		return "embedded [color=" + color + ", FName=" + FName + ", LName=" + LName + "]";
	}
	
	
	
	

}
