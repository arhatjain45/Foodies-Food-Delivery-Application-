package in.food.foodiesapi.service;

import in.food.foodiesapi.io.UserRequest;
import in.food.foodiesapi.io.UserResponse;

public interface UserService {
	UserResponse registerUser(UserRequest request);
	
	String findByUserId();
}
