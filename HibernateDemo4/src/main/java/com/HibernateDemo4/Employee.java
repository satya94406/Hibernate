package com.HibernateDemo4;

import javax.persistence.*;

@Entity
@Table(name="EMPLOYEE")
public class Employee 
{
  @Id
  @GeneratedValue(strategy=GenerationType.AUTO)
  @Column(name="EMP_ID")
  private  int id;
  
  @Column(name = "EMP_NAME")
  private String name;
  
  @ManyToOne
  @JoinColumn(name="DEPT_ID")
  private Department department;
  
  public Employee() {}
  
  public Employee(String name, Department department) {
      this.name = name;
      this.department = department;
  }
  
  public int getId() { return id; }
  public void setId(int id) { this.id = id; }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public Department getDepartment() { return department; }
  public void setDepartment(Department department) 
  {
      this.department = department;
  }
}
