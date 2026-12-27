package com.mahi;
import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity 
public class Larper {
    @Id 
    private Integer id;
    private String name;
    private Boolean employed;

    //No arg constructor - initializes fields with default values (in this case they are all null due to the data types)
    public Larper(){
    }
    
    // Constructor with args - allows user to input whatever vars they want for their object to have
    public Larper(Integer id, String name, Boolean employed){
        this.id = id;
        this.name = name;
        this.employed = employed;
    }

    // Getters and Setters
    public Integer getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public Boolean getEmployed(){
        return employed;
    }

    public void setId(Integer id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setEmployed(Boolean employed){
        this.employed = employed;
    }

    @Override
    public boolean equals(Object obj){
        if(obj == null || getClass() != obj.getClass()){
            return false;
        }
        Larper other = (Larper) obj;
        return Objects.equals(id, other.id) && Objects.equals(name, other.name) && Objects.equals(employed, other.employed);
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(id, name, employed);
    }
}