package com.example.live.LMS.entity;

import com.example.live.LMS.userType;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
  @Id
  @Column(name = "studentId")
  private Long id;

  @Column(name = "name")
  private String name;

  @Column(name = "email")
  private String email;

  @Enumerated(EnumType.STRING)
  @Column(name = "userType")
  private userType type;

    public userType getType() {
        return type;
    }

    public void setType(userType type) {
        this.type = type;
    }


    public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }
}
