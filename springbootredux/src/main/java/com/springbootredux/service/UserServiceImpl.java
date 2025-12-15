package com.springbootredux.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import com.springbootredux.dao.UserDAO;
import com.springbootredux.model.User;
import com.springbootredux.utils.JwtTokenUtil;
import com.springbootredux.utils.Response;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserDAO userDAO;
	
	 @Autowired
    private JwtTokenUtil jwtTokenUtil;
	
	@Override
	@Transactional
	public Response registerUser(User user) {
		// TODO Auto-generated method stub
		return userDAO.registerUser(user);
	}

	@Override
	public Response loginUser(User user) {
		  Response response = userDAO.loginUser(user);

	        if (response.getOperation()) {
	            String token = jwtTokenUtil.generateToken(user.getEmail());
	            response.setToken(token);
	            System.out.println("JWT Token: " + token);  // Display the token in the console
	        }

	        return response;
}
}
