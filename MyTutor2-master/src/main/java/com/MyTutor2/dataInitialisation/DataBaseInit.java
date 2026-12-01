package com.MyTutor2.dataInitialisation;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


//The commandLineRunner is coming from Spring.
//It contains only one method -> run()

@Component
public class DataBaseInit implements CommandLineRunner {

    private CategoryInitialisation categoryService;
    private DataInitialisation initDataService;

    public DataBaseInit(CategoryInitialisation categoryService, DataInitialisation initDataService) {
        this.categoryService = categoryService;
        this.initDataService = initDataService;
    }


    //the run() method is triggered after Spring Boot has started.
    @Override
    public void run(String... args) throws Exception {

        categoryService.initCategories();
        initDataService.initData();

    }
}
