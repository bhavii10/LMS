////package com.example.lms_backend.controller;
////
////import com.example.lms_backend.model.User;
////import com.example.lms_backend.repository.UserRepository;
////import com.example.lms_backend.security.JwtUtil;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.http.ResponseEntity;
////import org.springframework.security.crypto.password.PasswordEncoder;
////import org.springframework.web.bind.annotation.*;
////
////import java.util.*;
////
////@RestController
////@RequestMapping("/api/auth")
////@CrossOrigin(origins = "http://localhost:3000") // allow React frontend
////public class AuthController {
////
////    @Autowired
////    private UserRepository userRepo;
////
////    @Autowired
////    private PasswordEncoder passwordEncoder;
////
////    @Autowired
////    private JwtUtil jwtUtil;
////
////    // ✅ REGISTER ENDPOINT
////    @PostMapping("/register")
////    public ResponseEntity<?> register(@RequestBody User user) {
////        try {
////            // Check if email already exists
////            if (userRepo.findByEmail(user.getEmail()).isPresent()) {
////                return ResponseEntity.badRequest().body("❌ Email already registered");
////            }
////
////            // Encode password and save user
////            user.setPassword(passwordEncoder.encode(user.getPassword()));
////            User saved = userRepo.save(user);
////
////            return ResponseEntity.ok("✅ User registered successfully with id: " + saved.getId());
////        } catch (Exception e) {
////            return ResponseEntity.status(500).body("❌ Registration failed: " + e.getMessage());
////        }
////    }
////
////    // ✅ LOGIN ENDPOINT
////    @PostMapping("/login")
////    public ResponseEntity<?> login(@RequestBody User user) {
////        try {
////            User existing = userRepo.findByEmail(user.getEmail())
////                    .orElseThrow(() -> new RuntimeException("User not found"));
////
////            if (!passwordEncoder.matches(user.getPassword(), existing.getPassword())) {
////                return ResponseEntity.badRequest().body("❌ Invalid email or password");
////            }
////
////            String token = jwtUtil.generateToken(existing.getEmail());
////
////            Map<String, String> response = new HashMap<>();
////            response.put("token", token);
////
////            return ResponseEntity.ok(response); // ✅ added return statement
////        } catch (Exception e) {
////            return ResponseEntity.status(500).body("❌ Login failed: " + e.getMessage());
////        }
////    }
////}
//
//
//
//
//package com.example.lms_backend.controller;
//
//import com.example.lms_backend.model.Role;
//import com.example.lms_backend.model.User;
//import com.example.lms_backend.repository.UserRepository;
//import com.example.lms_backend.security.JwtUtil;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.*;
//
//@RestController
//@RequestMapping("/api/auth")
//@CrossOrigin(origins = "http://localhost:3000") // allow React frontend
//public class AuthController {
//
//    @Autowired
//    private UserRepository userRepo;
//
//    @Autowired
//    private PasswordEncoder passwordEncoder;
//
//    @Autowired
//    private JwtUtil jwtUtil;
//
//    // ✅ REGISTER
//    @PostMapping("/register")
//    public ResponseEntity<?> register(@RequestBody User user) {
//        try {
//            if (userRepo.findByEmail(user.getEmail()).isPresent()) {
//                return ResponseEntity.badRequest().body("❌ Email already registered");
//            }
//
//            // Encode password
//            user.setPassword(passwordEncoder.encode(user.getPassword()));
//
//            // Default role if null
//            if (user.getRole() == null) user.setRole(Role.STUDENT);
//
//            User saved = userRepo.save(user);
//
//            return ResponseEntity.ok("✅ User registered successfully with id: " + saved.getId());
//        } catch (Exception e) {
//            return ResponseEntity.status(500).body("❌ Registration failed: " + e.getMessage());
//        }
//    }
//
//    // ✅ LOGIN
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody User user) {
//        try {
//            User existing = userRepo.findByEmail(user.getEmail())
//                    .orElseThrow(() -> new RuntimeException("User not found"));
//
//            if (!passwordEncoder.matches(user.getPassword(), existing.getPassword())) {
//                return ResponseEntity.badRequest().body("❌ Invalid email or password");
//            }
//
//            String token = jwtUtil.generateToken(existing.getEmail());
//
//            Map<String, Object> response = new HashMap<>();
//            response.put("token", token);
//            response.put("role", existing.getRole().toString()); // send role
//
//            return ResponseEntity.ok(response);
//        } catch (Exception e) {
//            return ResponseEntity.status(500).body("❌ Login failed: " + e.getMessage());
//        }
//    }
//}
//
//








package com.example.lms_backend.controller;

import com.example.lms_backend.model.Role;
import com.example.lms_backend.model.User;
import com.example.lms_backend.repository.UserRepository;
import com.example.lms_backend.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/auth")
// @CrossOrigin(origins = "http://localhost:3000") // ❌ Remove this line

public class AuthController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // ✅ REGISTER
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        try {
            if (userRepo.findByEmail(user.getEmail()).isPresent()) {
                return ResponseEntity.badRequest().body("❌ Email already registered");
            }

            // Encode password
            user.setPassword(passwordEncoder.encode(user.getPassword()));

            // Default role if null
            if (user.getRole() == null) user.setRole(Role.STUDENT);

            User saved = userRepo.save(user);

            return ResponseEntity.ok("✅ User registered successfully with id: " + saved.getId());
        } catch (Exception e) {
            return ResponseEntity.status(500).body("❌ Registration failed: " + e.getMessage());
        }
    }

    // ✅ LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        try {
            User existing = userRepo.findByEmail(user.getEmail())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            if (!passwordEncoder.matches(user.getPassword(), existing.getPassword())) {
                return ResponseEntity.badRequest().body("❌ Invalid email or password");
            }

            String token = jwtUtil.generateToken(existing.getEmail());

            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("role", existing.getRole().toString()); // send role

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("❌ Login failed: " + e.getMessage());
        }
    }
}
