package com.example.udemy.udemyclass.service;

import com.example.udemy.udemyclass.dao.UserRepository;
import com.example.udemy.udemyclass.dto.BookUserRequest;
import com.example.udemy.udemyclass.dto.BookUserResponse;
import com.example.udemy.udemyclass.model.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public BookUserResponse registerUser(BookUserRequest bookUserRequest) {
        userRepository.findByUsername(bookUserRequest.getUsername())
            .ifPresent(user -> {
                throw new RuntimeException(
                    "User already exists with firstname: " + bookUserRequest.getUsername()
                );
            });

        User user = new User();   
        user.setUsername(bookUserRequest.getUsername()); 
        user.setPassword("defaultPassword"); 
        user.setEmail(bookUserRequest.getEmail());
        user.setPhone(bookUserRequest.getPhone());
        user.setRole("USER"); 
        user.setAddress(bookUserRequest.getAddress());
        user.setCity(bookUserRequest.getCity());
        user.setState(bookUserRequest.getState());
        user.setZipCode(bookUserRequest.getZipCode());
        user.setCountry(bookUserRequest.getCountry());

        this.userRepository.save(user);

        return new BookUserResponse(
            user.getUsername(),
            user.getEmail(),
            user.getPhone(),
            user.getAddress(),
            user.getCity(),
            user.getState(),
            user.getZipCode(),
            user.getCountry(),
            "User registered successfully!"
        );
    }

    public BookUserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        return new BookUserResponse(
            user.getUsername(),
            user.getEmail(),
            user.getPhone(),
            user.getAddress(),
            user.getCity(),
            user.getState(),
            user.getZipCode(),
            user.getCountry(),
            "User found successfully!"
        );
    }

    public BookUserResponse updateUser(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
                userRepository.save(user);

        return new BookUserResponse(
            user.getUsername(),
            user.getEmail(),
            user.getPhone(),
            user.getAddress(),
            user.getCity(),
            user.getState(),
            user.getZipCode(),
            user.getCountry(),
            "User updated successfully!"
        );
    }

    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        userRepository.delete(user);
    }
}
