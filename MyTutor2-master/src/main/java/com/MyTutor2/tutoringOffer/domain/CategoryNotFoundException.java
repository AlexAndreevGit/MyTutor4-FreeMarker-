package com.MyTutor2.tutoringOffer.domain;

public class CategoryNotFoundException extends Exception{

    //test in the comment

    public CategoryNotFoundException(CategoryNameEnum categoryName){
        super("Category not found with name: " + categoryName);

    }

}
