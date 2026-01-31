package com.cydeo.Controller;


import com.cydeo.annotation.ExecutionTime;
import com.cydeo.dto.ResponseWrapper;
import com.cydeo.dto.UserDTO;
import com.cydeo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
@Tag(name= "User Controller", description= "User API")
public class UserController {


    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }

    //returns all users
    @ExecutionTime
    @GetMapping
    public ResponseEntity<ResponseWrapper> getUsers(){

        List<UserDTO> userDTOList= userService.listAllUsers();

        return ResponseEntity.ok(new ResponseWrapper("Users are successfully retrieved", userDTOList));
    }

    // return specific user
    @GetMapping("/{username}")
    public ResponseEntity<ResponseWrapper> getUserByUserName(@PathVariable("username") String username){

        UserDTO userDTO= userService.findByUserName(username);

        return ResponseEntity.ok(new ResponseWrapper("User is successfully retrieved", userDTO));
    }

    //creating a user
    // since we are creating something use Post
    @PostMapping
    public ResponseEntity<ResponseWrapper> createUser(@RequestBody @Valid UserDTO user){

        userService.save(user);

        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseWrapper("User is successfully created", 201));
    }

    //updating user
    //Since we are updating something we use put
    @PutMapping("/{username}")
    public ResponseEntity<ResponseWrapper> updateUser(@PathVariable("username") String username, @RequestBody UserDTO user){

        userService.update(username, user);

        return ResponseEntity.ok(new ResponseWrapper("User is updated"));
    }

    @DeleteMapping("/{username}")
    public ResponseEntity<ResponseWrapper> deleteUser(@PathVariable("username") String username){

        userService.delete((username));

        return ResponseEntity.ok(new ResponseWrapper("user is deleted"));
    }



}
