package com.cookieclicker.backend.model;

import jakarta.persistence.*;

@Entity
public class Helper {
    @Id
    private Integer id;
    private String name;
    private Integer count;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    public Helper() {}

    public Helper(Integer id, String name, Integer count, User user) {
        this.id = id;
        this.name = name;
        this.count = count;
        this.user = user;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getCount() { return count; }
    public void setCount(Integer count) { this.count = count; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
