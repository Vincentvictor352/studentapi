package com.springproject.StudentApi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "student_table")
public class Student {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private int id;

 private String firstName;
 private String lastName;
 private int age;
 private String phoneNumber;
 private String emailAddress;
 private String homeTown;
 private String homeCountry;

 public Student() {
  // Default constructor required by JPA
 }

 public Student(String firstName, String lastName, int age, String phoneNumber,
                String emailAddress, String homeTown, String homeCountry) {
  this.firstName = firstName;
  this.lastName = lastName;
  this.age = age;
  this.phoneNumber = phoneNumber;
  this.emailAddress = emailAddress;
  this.homeTown = homeTown;
  this.homeCountry = homeCountry;
 }

 // Getters and Setters

 public int getId() {
  return id;
 }

 public void setId(int id) {
  this.id = id;
 }

 public String getFirstName() {
  return firstName;
 }

 public void setFirstName(String firstName) {
  this.firstName = firstName;
 }

 public String getLastName() {
  return lastName;
 }

 public void setLastName(String lastName) {
  this.lastName = lastName;
 }

 public int getAge() {
  return age;
 }

 public void setAge(int age) {
  this.age = age;
 }

 public String getPhoneNumber() {
  return phoneNumber;
 }

 public void setPhoneNumber(String phoneNumber) {
  this.phoneNumber = phoneNumber;
 }

 public String getEmailAddress() {
  return emailAddress;
 }

 public void setEmailAddress(String emailAddress) {
  this.emailAddress = emailAddress;
 }

 public String getHomeTown() {
  return homeTown;
 }

 public void setHomeTown(String homeTown) {
  this.homeTown = homeTown;
 }

 public String getHomeCountry() {
  return homeCountry;
 }

 public void setHomeCountry(String homeCountry) {
  this.homeCountry = homeCountry;
 }

 @Override
 public String toString() {
  return "Student{" +
          "id=" + id +
          ", firstName='" + firstName + '\'' +
          ", lastName='" + lastName + '\'' +
          ", age=" + age +
          ", phoneNumber='" + phoneNumber + '\'' +
          ", emailAddress='" + emailAddress + '\'' +
          ", homeTown='" + homeTown + '\'' +
          ", homeCountry='" + homeCountry + '\'' +
          '}';
 }
}
