package com.example.recyclerandcardview;

public class ProfileItem {

    String name, email, city, skills;

    public ProfileItem(String name, String email, String city, String skills) {
        this.name = name;
        this.email = email;
        this.city = city;
        this.skills = skills;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCity() { return city; }
    public String getSkills() { return skills; }
}