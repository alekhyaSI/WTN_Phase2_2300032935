package com.wtn.student.entity;
import jakarta.persistence.*;
@Entity
public class Address {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String city; private String state; private String postalCode;
 public Address() {}
 public Address(String city,String state,String postalCode){this.city=city;this.state=state;this.postalCode=postalCode;}
 public Long getId(){return id;} public String getCity(){return city;} public void setCity(String v){city=v;}
 public String getState(){return state;} public void setState(String v){state=v;}
 public String getPostalCode(){return postalCode;} public void setPostalCode(String v){postalCode=v;}
}
