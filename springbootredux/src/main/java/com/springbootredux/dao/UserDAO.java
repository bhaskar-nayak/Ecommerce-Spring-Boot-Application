package com.springbootredux.dao;

import com.springbootredux.model.User;
import com.springbootredux.utils.Response;

public interface UserDAO {
	public Response registerUser(User user);
	public Response loginUser(User user);
	public User findByUsername(String username);
}
