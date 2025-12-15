package com.springbootredux.service;

import com.springbootredux.model.User;
import com.springbootredux.utils.Response;

public interface UserService {
	public Response registerUser(User user);
	public Response loginUser(User user);
}
