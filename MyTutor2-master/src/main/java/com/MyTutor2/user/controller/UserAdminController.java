package com.MyTutor2.user.controller;

import com.MyTutor2.tutoringOffer.domain.TutorialNotFoundException;
import com.MyTutor2.user.domain.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class UserAdminController {

    private final UserService userService;

    public UserAdminController(UserService userService) {
        this.userService = userService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/removeByAdmin/{id}")
    public String removeUserByAdmin(@PathVariable("id") Long userId) throws TutorialNotFoundException {

        userService.deleteUserById(userId);

        return "redirect:/admin/statisticsFM";
    }

}
