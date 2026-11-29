package com.MyTutor2.assistant.controller;

import com.MyTutor2.assistant.application.AssistantQueryService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/tutorials")   // same base path as before, so the JS and the header link keep working
public class AssistantController {

    private final AssistantQueryService assistantQueryService;

    public AssistantController(AssistantQueryService assistantQueryService) {
        this.assistantQueryService = assistantQueryService;
    }

    @PostMapping("/ask-question")
    public ResponseEntity<Map<String, Object>> askQuestion(@RequestBody Map<String, String> payload) {
        Map<String, Object> response = new HashMap<>();
        String query = payload.get("query");

        String answer = assistantQueryService.askQuestion(query);
        response.put("answer", answer);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/ask-questionFM")
    public String askQuestion2(Model model, Authentication auth) {

        model.addAttribute("isAuthenticated", auth != null && auth.isAuthenticated());
        boolean isAdmin = auth != null && auth.getAuthorities().stream()
                .anyMatch(grantedAuthority -> grantedAuthority.getAuthority().equals("ROLE_ADMIN"));
        model.addAttribute("hasRole_Admin", isAdmin);

        return "ask-questionFM";
    }

}
