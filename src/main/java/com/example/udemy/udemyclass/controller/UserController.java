package com.example.udemy.udemyclass.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.udemy.udemyclass.dto.BookUserRequest;
import com.example.udemy.udemyclass.dto.BookUserResponse;
import com.example.udemy.udemyclass.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody BookUserRequest bookUserRequest) {
        try {
            BookUserResponse bookUserResponse = this.userService.registerUser(bookUserRequest);
            return ResponseEntity.ok(bookUserResponse);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body("Error en la creación del usuario: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUser(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody BookUserRequest bookUserRequest) {
        try {
            BookUserResponse bookUserResponse = userService.updateUser(id);
            if (bookUserResponse == null) {
                return ResponseEntity.notFound().build();
            }
            bookUserResponse.setMessage("User updated successfully!");
            bookUserResponse.setUsername(bookUserRequest.getUsername());
            bookUserResponse.setEmail(bookUserRequest.getEmail());
            bookUserResponse.setPhone(bookUserRequest.getPhone());
            bookUserResponse.setAddress(bookUserRequest.getAddress());
            bookUserResponse.setCity(bookUserRequest.getCity());
            bookUserResponse.setState(bookUserRequest.getState());
            bookUserResponse.setZipCode(bookUserRequest.getZipCode());
            bookUserResponse.setCountry(bookUserRequest.getCountry());
            return ResponseEntity.ok(bookUserResponse);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body("Error updating user: " + e.getMessage());
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.ok("User deleted successfully!");
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body("Error deleting user: " + e.getMessage());
        }
    }
}
