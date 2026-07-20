package com.cfs.Security2.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = false,length = 50)
    private String name;

    @Column(length = 200)
    private String description;

    public Role(){};

    public Role(String name , String description){
        this.description = description;
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

    // Builder pattern

    public static RoleBuilder builder(){
        return new RoleBuilder();
    }

    public static class RoleBuilder {
        private String name;
        private String description;

        public RoleBuilder name(String name){
            this.name = name;
            return this;
        }
        public RoleBuilder description(String description){
            this.description = description;
            return this;
        }

        public Role build(){
            return new Role(name,description);
        }
    }
}
