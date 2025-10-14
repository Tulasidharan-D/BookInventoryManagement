package com.inventory.BookInventoryManagement.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "permrole")
public class Permrole {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RoleID") // Make sure this column is the primary key
    private Long id;

    @Column(name = "RoleName", nullable = false, unique = true, length = 50)
    private String roleName;

    @Column(name = "Description", length = 255)
    private String description;


   
    public Permrole() {}

   
    public Permrole(Long id, String roleName, String description) {
        this.id = id;
        this.roleName = roleName;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

   
    @Override
    public String toString() {
        return "Permrole [id=" + id + ", roleName=" + roleName + ", description=" + description + "]";
    }
}