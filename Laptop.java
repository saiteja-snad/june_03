package org.snad.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Laptop {
@Id
private int id;
private String brand;
public Laptop() {
	
}
public Laptop(int id, String brand) {
	super();
	this.id = id;
	this.brand = brand;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getBrand() {
	return brand;
}
public void setBrand(String brand) {
	this.brand = brand;
}

}
