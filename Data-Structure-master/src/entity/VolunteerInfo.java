/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author Loy Ying Zheng
 */
public class VolunteerInfo implements Comparable<VolunteerInfo> {

    private String volunteerId = "";
    private String name = "";

    public VolunteerInfo(String volunteerId, String name) {
        this.volunteerId = volunteerId;
        this.name = name;
    }

    public String getVolunteerId() {
        return volunteerId;
    }

    public void setVolunteerId(String volunteerId) {
        this.volunteerId = volunteerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        if(volunteerId.isBlank()){
            return name;
        }else if (name.isBlank()){
            return volunteerId ;
        }else
        return "Volunteer ID: " + volunteerId + "|Name: " + name;
    }

    @Override
    public int compareTo(VolunteerInfo o) {
        return this.volunteerId.compareTo(o.volunteerId);
    }
}
