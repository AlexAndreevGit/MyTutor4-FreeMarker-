package com.MyTutor2.tutoringOffer.domain;

import com.MyTutor2.tutoringOffer.domain.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {

    Category findByName(CategoryNameEnum categoryNameEnum);

}
