package com.MyTutor2.tutoringOffer.domain;

import com.MyTutor2.user.domain.UserNotFoundException;
import com.MyTutor2.tutoringOffer.domain.model.TutorialAddDTO;
import com.MyTutor2.tutoringOffer.domain.model.TutorialEditDTO;
import com.MyTutor2.tutoringOffer.domain.model.TutorialViewDTO;
import com.MyTutor2.tutoringOffer.domain.model.TutoringOffer;

import java.util.List;

public interface TutorialsService {

    List<TutorialViewDTO> findAllByCategoryID(Long id);

    List<TutorialViewDTO> findAllTutoringOffersByUserId(Long id);

    List<TutorialViewDTO> findAllTutoringOffersByWordInTitleAndSubjectID(String word, Long subjectId);

    void addTutoringOffer(TutorialAddDTO tutorialAddDTO, String userName) throws CategoryNotFoundException, UserNotFoundException;

    void addTutoringOfferAfterEdit(TutorialEditDTO tutorialEditDTO, String userName) throws CategoryNotFoundException,UserNotFoundException;

    void removeOfferById(Long id) throws TutorialNotFoundException;

    TutorialEditDTO findTutorialByIdForEdit(Long id) throws TutorialNotFoundException;

    TutoringOffer findTutoringOfferByID(Long id);

    List<TutorialViewDTO> sortAlphabetically(List<TutorialViewDTO> offers);

    List<TutorialViewDTO> sortByDate(List<TutorialViewDTO> offers);


}
