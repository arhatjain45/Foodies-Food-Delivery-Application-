package in.food.foodiesapi.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import in.food.foodiesapi.io.UserRequest;
import in.food.foodiesapi.io.UserResponse;
import in.food.foodiesapi.service.UserService;
import lombok.AllArgsConstructor;


@CrossOrigin(origins = "http://localhost:5173")
@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class UserController {

    private final UserService userService;
    

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@RequestBody UserRequest request) {
        return userService.registerUser(request);
    }
}

