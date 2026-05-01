package org.example.model;

public class Devotee {
    public String name;
    public String email;
    public String phone;
    public String city;
    public String state;
    public String memberId;
    public String joinDate;
    public String membershipType;

    public Devotee(String name, String email, String phone, String city, String state,
                   String memberId, String joinDate, String membershipType) {
        this.name = name; this.email = email; this.phone = phone;
        this.city = city; this.state = state; this.memberId = memberId;
        this.joinDate = joinDate; this.membershipType = membershipType;
    }
}
