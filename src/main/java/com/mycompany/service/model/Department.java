package com.mycompany.service.model;

import java.util.HashSet;
import java.util.Set;

public class Department {

    private int id;
    private String name;
    private Set<Manager> managers=
            new HashSet<Manager>(0);

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Manager> getManagers() {
        return managers;
    }

    public void setManagers(Set<Manager> managers) {
        this.managers = managers;
    }
}
