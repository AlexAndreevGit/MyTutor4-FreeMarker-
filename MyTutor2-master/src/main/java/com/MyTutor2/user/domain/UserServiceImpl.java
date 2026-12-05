package com.MyTutor2.user.domain;

import com.MyTutor2.tutoringOffer.domain.TutorialNotFoundException;
import com.MyTutor2.tutoringOffer.domain.model.TutorialViewDTO;
import com.MyTutor2.user.domain.model.UserDTO;
import com.MyTutor2.user.domain.model.UserRegisterDTO;
import com.MyTutor2.exchangerate.domain.ExRateServiceImpl;
import com.MyTutor2.user.domain.model.User;
import com.MyTutor2.user.domain.model.UserRoleEntity;
import com.MyTutor2.tutoringOffer.domain.TutorialsService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true) //performace reasones for methods taht only are reading
public class UserServiceImpl implements UserService {


    @PersistenceContext //is used to mark the EntytyManager object for dependency injection
    private EntityManager entityManager; //is used to interact with the persistence context


    private UserRepository userRepository;
    private ModelMapper modelMapper;
    private PasswordEncoder passwordEncoder;
    private UserRoleRepository userRoleRepository;
    private TutorialsService tutorialsService;
;

    private final Logger LOGGER = LoggerFactory.getLogger(ExRateServiceImpl.class);

    public UserServiceImpl(UserRepository userRepository,
                           ModelMapper modelMapper,
                           PasswordEncoder passwordEncoder,
                           UserRoleRepository userRoleRepository,
                           TutorialsService tutorialsService,
                           EntityManager entityManager) {
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;
        this.userRoleRepository = userRoleRepository;
        this.tutorialsService = tutorialsService;
        this.entityManager = entityManager;
    }

    @Override
    public List<UserDTO> findAllUsersAsDTO() {

        List<User> allUsers = userRepository.findAll();

        if (allUsers != null && !allUsers.isEmpty()) {
            List<UserDTO> userDTOs = new ArrayList<>();
            for (User user : allUsers) {

                if (user.getId() == 1L) {
                    continue;
                }

                UserDTO userDTO = modelMapper.map(user, UserDTO.class);
                userDTOs.add(userDTO);
            }
            return userDTOs;
        }

        return List.of();
    }

    @Override
    @Transactional // overrides @Transactional(readOnly = true)
    public void registerUser(UserRegisterDTO userRegisterDTO) {

        User user = modelMapper.map(userRegisterDTO, User.class);
        user.setPassword(passwordEncoder.encode(userRegisterDTO.getPassword()));

        UserRoleEntity userRoleEntity = userRoleRepository.findById(1L).get();
        List<UserRoleEntity> userRoles = new ArrayList<>();
        userRoles.add(userRoleEntity);
        user.setRoles(userRoles);

        userRepository.save(user);

        LOGGER.info("A new user with the name {} was created.",user.getName());


    }

    @Transactional  // overrides @Transactional(readOnly = true) because multiple steps
    @Override
    public void deleteUser(User logedInUser) throws TutorialNotFoundException {

        //delete all tutoring offers associated with this user
        List<TutorialViewDTO> submittedByMeTutorialsAsView = tutorialsService.findAllTutoringOffersByUserId(logedInUser.getId());

        //delete all offers associated with this user
        for (TutorialViewDTO tutorialViewDTO : submittedByMeTutorialsAsView) {
            tutorialsService.removeOfferById(tutorialViewDTO.getId());
        }


        entityManager.createNativeQuery("DELETE FROM user_roles WHERE user_id = ?")
                .setParameter(1, logedInUser.getId())
                .executeUpdate();

        logedInUser.getRoles().clear();

        userRepository.delete(logedInUser);
        System.out.println();


    }

    @Transactional
    @Override
    public void deleteUserById(Long userId) throws TutorialNotFoundException {
        User user = userRepository.findById(userId).orElse(null);
        if (user != null) {

            List<TutorialViewDTO> submittedByMeTutorialsAsView = tutorialsService.findAllTutoringOffersByUserId(user.getId());

            for (TutorialViewDTO tutorialViewDTO : submittedByMeTutorialsAsView) {
                tutorialsService.removeOfferById(tutorialViewDTO.getId());
            }

            user.getRoles().clear();

            userRepository.delete(user);

            LOGGER.info("User with id: {} was deleted.", userId);
        } else {
            LOGGER.warn("User with id: {} not found.", userId);
        }
    }

    @Override
    public User findUserById(Long id) throws TutorialNotFoundException {

        return userRepository.findById(id).orElseThrow(() -> new TutorialNotFoundException(id));  //TODO update error
    }

    @Override
    public User findUserByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }

    @Override
    public List<User> findAllUsers() {

        List<User> allUsers = userRepository.findAll();

        return allUsers.stream().filter(user -> !user.getId().equals((long)1)).collect(Collectors.toList());

    }

}
