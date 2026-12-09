package com.MyTutor2.tutoringOffer.domain.model;


import com.MyTutor2.general.entity.BaseEntity;
import com.MyTutor2.user.domain.model.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

@Entity
@Table(name = "tutoringOffer")
public class TutoringOffer extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Column
    private String description;

    @Column
    @Positive
    private Double price;

    @ManyToOne
    private Category category;

    @ManyToOne
    private User addedBy;

    @Column
    private LocalDate createdOn;

    public TutoringOffer(String name, String description, Double price, Category category, User addedBy,LocalDate createdOn) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.addedBy = addedBy;
        this.createdOn = createdOn;
    }

    public TutoringOffer(String name, String description, Double price, Category category, User addedBy) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.addedBy = addedBy;

    }

    public TutoringOffer() {
        //JPA
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public User getAddedBy() {
        return addedBy;
    }

    public void setAddedBy(User addedBy) {
        this.addedBy = addedBy;
    }

    public LocalDate getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(LocalDate createdOn) {
        this.createdOn = createdOn;
    }
}
