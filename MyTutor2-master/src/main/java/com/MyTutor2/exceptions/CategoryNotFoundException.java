package com.MyTutor2.exceptions;

import com.MyTutor2.model.enums.CategoryNameEnum;

public class CategoryNotFoundException extends Exception{

    //test in the comment

    public CategoryNotFoundException(CategoryNameEnum categoryName){
        super("Category not found with name: " + categoryName);

    }

}
