package com.MyTutor2.tutoringOffer.domain;

public class TutorialNotFoundException extends RuntimeException {

    public TutorialNotFoundException(Long id) {
        super("Tutorial not found with id: " + id);
    }
}
