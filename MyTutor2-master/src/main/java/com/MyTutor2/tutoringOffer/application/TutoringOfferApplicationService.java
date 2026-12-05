package com.MyTutor2.tutoringOffer.application;

import com.MyTutor2.exchangerate.domain.ExRateServiceImpl;
import com.MyTutor2.tutoringOffer.domain.TutorialNotFoundException;
import com.MyTutor2.tutoringOffer.domain.TutorialsService;
import com.MyTutor2.tutoringOffer.domain.model.TutoringOffer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional
@Service
public class TutoringOfferApplicationService {

    private final TutorialsService tutorialsService;

    private final Logger LOGGER = LoggerFactory.getLogger(ExRateServiceImpl.class);

    public TutoringOfferApplicationService(TutorialsService tutorialsService) {
        this.tutorialsService = tutorialsService;
    }

    public void removeOfferFromMyOffers(Long id, String userName) {

        TutoringOffer offer = tutorialsService.findTutoringOfferByID(id);

        if (offer == null) {
            throw new TutorialNotFoundException(id);
        }

        if (!offer.getAddedBy().getUsername().equals(userName)) {
            LOGGER.warn("The user: {} tried to delete offer with id: {} that belongs to somebody else.", userName, id);
            throw new AccessDeniedException("Access denied");
        }

        tutorialsService.removeOfferById(id);

    }
}
