package com.DevWeb.DevWeb.Model;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

public class Developer {
    private Long id;
    private String name;
    private String email;
    private String Bio;
    private String city;
    private List<String> skills;
    private String LinkedInURL;
    private String GitHubURL;
    private Double yearsOfExperience;
    private LocalDateTime createdAt;


    public Developer(){
        createdAt = LocalDateTime.now();
    }

    Developer(Long id, String name,String email){
        this.id = id;
        this.name = name;
        this.email = email;
        this.skills = new ArrayList<>();
        createdAt = LocalDateTime.now();
    }

    //------Getters and Setters

    public Long getId(){
        return this.id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName(){
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBio() {
        return Bio;
    }

    public void setBio(String bio) {
        Bio = bio;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        if(skills == null){
            this.skills = skills;
        }
    }

    public void addSkill(String skill){
        if(skills == null){
            skills = new ArrayList<>();
        }
        this.skills.add(skill);
    }

    public void addSkills(List<String> skills){
        if(skills ==  null){
            this.skills = skills;
        }else{
            this.skills.addAll(skills);
        }
    }

    public Double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(Double yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getGitHubURL() {
        return GitHubURL;
    }

    public void setGitHubURL(String gitHubURL) {
        GitHubURL = gitHubURL;
    }

    public String getLinkedInURL() {
        return LinkedInURL;
    }

    public void setLinkedInURL(String linkedInURL) {
        LinkedInURL = linkedInURL;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}