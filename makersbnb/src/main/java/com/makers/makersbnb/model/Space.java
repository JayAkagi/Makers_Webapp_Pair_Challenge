package com.makers.makersbnb.model;
import jakarta.persistence.*;

@Entity

@Table(name = "SPACES")
public class Space {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private Float price;

    public Space(){

    }

    public Space(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }
    public void setame(String name){
        this.name = name;
    }

    public String getDescription(){
        return this.description;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public float getPrice(){
        return this.price;
    }

    public void setPrice(Float price){
        this.price = price;
    }
}
