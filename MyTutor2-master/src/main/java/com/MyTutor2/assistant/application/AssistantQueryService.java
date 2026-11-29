package com.MyTutor2.assistant.application;

import com.MyTutor2.assistant.domain.AnswerProvider;
import org.springframework.stereotype.Service;

@Service
public class AssistantQueryService {

    private final AnswerProvider answerProvider;

    public AssistantQueryService(AnswerProvider answerProvider) {
        this.answerProvider = answerProvider;
    }

    public String askQuestion(String question) {
        String prompt = "You are a helpful chatbot that assists people with their questions about programming, mathematics and data science. " +
                "Make sure to answer the question as best as you can, providing some context. Keep in mind that the person asking" +
                "the question is probably a junior developer or a student, so make sure to keep the answer simple and explain any complex concepts" +
                "The question is" + question;

        return answerProvider.answer(prompt);
    }

}
