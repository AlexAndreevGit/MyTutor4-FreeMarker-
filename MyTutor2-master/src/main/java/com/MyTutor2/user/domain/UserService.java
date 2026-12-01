package com.MyTutor2.user.domain;


import com.MyTutor2.tutoringOffer.domain.TutorialNotFoundException;
import com.MyTutor2.user.domain.model.UserDTO;
import com.MyTutor2.user.domain.model.UserRegisterDTO;
import com.MyTutor2.user.domain.model.User;

import java.util.List;

public interface UserService {
    List<UserDTO> findAllUsersAsDTO() ;

    void registerUser(UserRegisterDTO userRegisterDTO);

    void deleteUser(User logedInUser) throws TutorialNotFoundException;

    void deleteUserById(Long userId) throws TutorialNotFoundException;

    User findUserById(Long id) throws TutorialNotFoundException;

    User findUserByUsername(String username);

    List<User> findAllUsers();
}
