package com.springbootredux.controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springbootredux.model.User;
import com.springbootredux.service.UserService;
import com.springbootredux.utils.JwtTokenUtil;
import com.springbootredux.utils.MailSender;
import com.springbootredux.utils.Response;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

//@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
@RestController
public class UserController {
	@Autowired
	UserService userService;
	
	@Autowired
	private MailSender mailSender;
	
	@Autowired
	  private JwtTokenUtil jwtTokenUtil;
	@GetMapping("/health")
	public String healthcheck() {
		return "App is working super smooth";	
	}
	
	  @PostMapping("/register")
	    public ResponseEntity<?> register(@RequestBody User user) {
	        Response response = userService.registerUser(user);
	        if (response.getOperation()) {
	            try {
	                int statusCode = mailSender.sendRegistrationConfirmation(user.getEmail());
	                System.out.println("Status Code: " + statusCode);
	            } catch (IOException e) {
	                e.printStackTrace();
	            }
	        }
	        return new ResponseEntity<>(response, response.getOperation() ? HttpStatus.CREATED : HttpStatus.BAD_REQUEST);
	    }
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@PostMapping("/login")
	public ResponseEntity login(@RequestBody User user) {
		Response response = userService.loginUser(user);
		 if (response.getOperation()) {
		        String token = jwtTokenUtil.generateToken(user.getEmail());
		        response.setToken(token);
		        return new ResponseEntity<>(response, HttpStatus.OK);
		    } else {
		        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		    }
	}
	@PostMapping("/logout")
	public ResponseEntity<Void> logout(HttpServletRequest request, HttpServletResponse response) {
	    // Invalidate the session
	    request.getSession().invalidate();
	    return ResponseEntity.ok().build();
	}
}