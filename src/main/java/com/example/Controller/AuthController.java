package com.example.Controller;

import com.example.Entities.User;
import com.example.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173") // Allow requests from Vite dev server
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    // User registration
    @PostMapping("/register")
    public ResponseEntity<Map<String, Object>> registerUser(@RequestBody User user) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            User savedUser = userService.registerUser(user);
            
            // Create response without password
            Map<String, Object> userInfo = new HashMap<>();
            userInfo.put("id", savedUser.getId());
            userInfo.put("email", savedUser.getEmail());
            userInfo.put("firstName", savedUser.getFirstName());
            userInfo.put("lastName", savedUser.getLastName());
            userInfo.put("role", savedUser.getRole());
            userInfo.put("createdAt", savedUser.getCreatedAt());
            
            response.put("success", true);
            response.put("message", "User registered successfully");
            response.put("user", userInfo);
            
            return ResponseEntity.ok(response);
            
        } catch (RuntimeException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // User login
    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> loginUser(@RequestBody Map<String, String> loginRequest) {
        Map<String, Object> response = new HashMap<>();
        
        String email = loginRequest.get("email");
        String password = loginRequest.get("password");
        
        Optional<User> userOpt = userService.loginUser(email, password);
        
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            
            // Create response without password
            Map<String, Object> userInfo = new HashMap<>();
            userInfo.put("id", user.getId());
            userInfo.put("email", user.getEmail());
            userInfo.put("firstName", user.getFirstName());
            userInfo.put("lastName", user.getLastName());
            userInfo.put("phone", user.getPhone());
            userInfo.put("address", user.getAddress());
            userInfo.put("role", user.getRole());
            
            response.put("success", true);
            response.put("message", "Login successful");
            response.put("user", userInfo);
            
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "Invalid email or password");
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    // Check if email exists
    @PostMapping("/check-email")
    public ResponseEntity<Map<String, Object>> checkEmail(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        String email = request.get("email");
        
        boolean exists = userService.emailExists(email);
        response.put("exists", exists);
        
        return ResponseEntity.ok(response);
    }
    
    // Get user profile
    @GetMapping("/profile/{id}")
    public ResponseEntity<Map<String, Object>> getUserProfile(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        
        Optional<User> userOpt = userService.getUserById(id);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            
            Map<String, Object> userInfo = new HashMap<>();
            userInfo.put("id", user.getId());
            userInfo.put("email", user.getEmail());
            userInfo.put("firstName", user.getFirstName());
            userInfo.put("lastName", user.getLastName());
            userInfo.put("phone", user.getPhone());
            userInfo.put("address", user.getAddress());
            userInfo.put("role", user.getRole());
            userInfo.put("createdAt", user.getCreatedAt());
            
            response.put("success", true);
            response.put("user", userInfo);
            return ResponseEntity.ok(response);
        } else {
            response.put("success", false);
            response.put("message", "User not found");
            return ResponseEntity.notFound().build();
        }
    }
    
 // Update user profile
    @PutMapping("/profile/{id}")
    public ResponseEntity<Map<String, Object>> updateUserProfile(
            @PathVariable Long id,
            @RequestBody User userDetails) {

        Map<String, Object> response = new HashMap<>();

        try {
            User updatedUser = userService.updateUser(id, userDetails);

            // Prepare response without exposing password
            Map<String, Object> userInfo = new HashMap<>();
            userInfo.put("id", updatedUser.getId());
            userInfo.put("email", updatedUser.getEmail());
            userInfo.put("firstName", updatedUser.getFirstName());
            userInfo.put("lastName", updatedUser.getLastName());
            userInfo.put("phone", updatedUser.getPhone());
            userInfo.put("address", updatedUser.getAddress());
            userInfo.put("role", updatedUser.getRole());
            userInfo.put("createdAt", updatedUser.getCreatedAt());

            response.put("success", true);
            response.put("message", "Profile updated successfully");
            response.put("user", userInfo);

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
}