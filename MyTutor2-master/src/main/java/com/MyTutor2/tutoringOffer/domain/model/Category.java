package com.MyTutor2.tutoringOffer.domain.model;

import com.MyTutor2.general.entity.BaseEntity;
import com.MyTutor2.tutoringOffer.domain.CategoryNameEnum;
import jakarta.persistence.*;

@Entity
@Table(name = "TutoringCategory")
public class Category extends BaseEntity {

    @Column(nullable = false, unique = true)
    @Enumerated(EnumType.STRING)
    private CategoryNameEnum name;

    @Column
    private String description;


    public Category(CategoryNameEnum name){
        this.name=name;
    }

    public CategoryNameEnum getName() {
        return name;
    }

    public Category() {
    }


    public void setName(CategoryNameEnum name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
