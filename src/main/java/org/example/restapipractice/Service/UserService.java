package org.example.restapipractice.Service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.restapipractice.Controllers.AccountType;
import org.example.restapipractice.DTO.CreateUserRequest;
import org.example.restapipractice.DTO.RegistrationRequest;
import org.example.restapipractice.DTO.UserResponse;
import org.example.restapipractice.Entity.User;
import org.example.restapipractice.Repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@RequiredArgsConstructor
@Service
public class UserService {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private static final Logger logger =
           LoggerFactory.getLogger(UserService.class);


    public UserResponse createUser (CreateUserRequest request) {
        User user = new User();

        user.setUserName(request.name());
        user.setEmailAddress(request.email());

        User savedUser = userRepository.save(user);

        System.out.println(savedUser.getId());
        Long id = savedUser.getId();

        logger.info("User created");
        return new UserResponse(id, user.getUserName(), user.getEmailAddress(), user.getRole());
    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public UserResponse getUser(Long userId) {
        User user = userRepository.findUserById(userId);

        return new UserResponse(user.getId(), user.getUserName(), user.getEmailAddress(),
                user.getRole());

    }

    public Optional<User> getUserByUsername(String username) {

            return userRepository.findUserByUserName(username);
    }

    public boolean getUserByEmail (String email, String pw) {

        Optional<User> user = userRepository.findUserByEmailAddress(email);


        if (user.isEmpty())
            return false;

        User founduser = user.get();

        String storedPw = founduser.getPassword();

        boolean matches = passwordEncoder.matches(pw, storedPw);
        return matches;
        }

        public User getUserByEmail (String email) {
            Optional<User> user = userRepository.findUserByEmailAddress(email);

            return user.orElse(null);
    }

        public void registerUser(@Valid RegistrationRequest registrationRequest) {
        User user = new User();
        user.setUserName(registrationRequest.getUserName());
        user.setEmailAddress(registrationRequest.getEmailAddress());

        user.setRole(AccountType.USER);
        String rawPassword = registrationRequest.getPassword();
        String encodedPassword = passwordEncoder.encode(rawPassword);

        logger.info("User registered");
        user.setPassword(encodedPassword);
        userRepository.save(user);
    }


}
