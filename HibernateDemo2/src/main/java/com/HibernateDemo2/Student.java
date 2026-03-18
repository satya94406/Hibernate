package com.HibernateDemo2;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "student")
public class Student {
  
	@Id
	private String name;
	private int id;
	private String city;
	
	public Student(){}
	
	public Student(String name , int id , String city)
	{
		this.name=name;
		this.id=id;
		this.city=city;
	}
	
	public int getId() 
	{
		return id;
	}
	
	public String getName()
	{
		return name;
	}
	
	public String getCity()
	{
		return city;
	}
	
	public void setId(int id)
	{
		this.id=id;
	}
	
	public void setName(String name)
	{
		this.name=name;
	}
	
	public void setCity(String city)
	{
		this.city=city;
	}
}
