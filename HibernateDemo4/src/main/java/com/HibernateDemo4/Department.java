package com.HibernateDemo4;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name="Department")
public class Department 
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="DEPT_ID")
    private int id;
    
    @Column(name="DEPT_NAME")
    private String name;
    
    @OneToMany(mappedBy = "department", cascade=CascadeType.ALL)
    private List<Employee>employees;
    
    
    public Department() {}
    
    public Department(String name)
    {
    	this.name=name;
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) 
    {
        this.employees = employees;
    }
}

