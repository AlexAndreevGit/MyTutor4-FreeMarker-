package com.myTutor2.service.impl;

import com.MyTutor2.tutoringOffer.domain.model.Category;
import com.MyTutor2.tutoringOffer.domain.CategoryRepository;
import com.MyTutor2.dataInitialisation.CategoryInitialisation;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;


@ExtendWith(MockitoExtension.class)  //used to enable mockitos features such as @Mock, @InjectMocks
public class CategoryInitialisationTest {

    @Mock
    private CategoryRepository mockCategoryRepository;

    @InjectMocks
    private CategoryInitialisation mockCategoryInitialisation;

    @Test
    void testCategoryInitialisation(){

        mockCategoryInitialisation.initCategories();

        //verify that the method save is called 3 times on mockCategoryRepository.
        verify(mockCategoryRepository,times(3)).save(any(Category.class));

    }

}
