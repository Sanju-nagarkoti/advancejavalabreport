//create a javabean class Employee with the properties --- name,post,salary and use it in a JSP.
package com.example;

import java.io.*;
public class Employee implements Serializable {
    private String name,post;
    private int salary;
    public Employee(){
        
    }
    public void setName(String name){
        this.name=name;
    }
    public void setPost(String post){
        this.post=post;
    }
    public void setSalary(int salary){
        this.salary=salary;
    }
    public String getName(){
        return name;
    }
    public String getPost(){
        return post;
    }
    public int getSalary(){
        return salary;
    }
}
