package com.app.ecom.controller;

import com.app.ecom.dto.UserRequest;
import com.app.ecom.dto.UserResponse;
import com.app.ecom.model.User;
import com.app.ecom.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//This is use of annotation at controller level

//We can also use the RequestMapping annotation at controller level.

@RequestMapping("/api/users") // now we have used RequestMapping here so we don't have to write "/api/users"
// again and again
@RestController
public class UserController {


    // Instead of Autowired we can also use getters and setters.
    // And also we can use Lombok class (under RestController use @RequiredArgsConstructor)
    // And use final keyword with @RequiredArgsConstructor (private final UserService userService)
    @Autowired
    private UserService userService;

    // this is use of annotation at method level
//    @GetMapping("/api/users") // without use of RequestMapping at controller level

    @GetMapping //with use of RequestMapping at controller level

    //Instead of using the annotation GetMapping we can also use annotation RequestMapping
    //But generally GetMapping is more preferred as it is more concise.

//    @RequestMapping(value = "/api/users", method = RequestMethod.GET)

    public ResponseEntity<List<UserResponse>> getAllUsers(){
        return new ResponseEntity<>(userService.fetchAllUsers(), HttpStatus.OK);
        //return ResponseEntity.ok(userService.fetchAllUsers()); another way to write the above return
        //ResponseEntity is used to modify the message we want to display when a certain work has been done.
    }

    //this is use of annotation at method level

//    @GetMapping("/api/users/{id}") // without use of RequestMapping at controller level
    @GetMapping("/{id}") // with use of RequestMapping at controller level
    public ResponseEntity<UserResponse> getUser(@PathVariable Long id){
//        User user = userService.fetchUser(id);
//        if(user == null) return ResponseEntity.notFound().build();
//        return ResponseEntity.ok(user);

//      below given are the changes w.r.t. the changes made in the UserService fetchUserid.

        return userService.fetchUser(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());

    }

    //This is use of annotation at method level

//    @PostMapping("/api/users") // without use of RequestMapping at controller level
    @PostMapping // with use of RequestMapping at controller level
    public ResponseEntity<String> createUser(@RequestBody UserRequest userRequest){
        userService.addUser(userRequest);
        return ResponseEntity.ok("User Added Successfully");
    }

//    @PutMapping("/api/users/{id}") // without use of RequestMapping at controller level
    @PutMapping("/{id}") // with use of RequestMapping at controller level
    public ResponseEntity<String> updateUser(@PathVariable Long id,
                                             @RequestBody UserRequest updatedUserRequest){
        boolean updated = userService.updateUser(id,updatedUserRequest);
        if(updated) return ResponseEntity.ok("User Updated Successfully");
        return ResponseEntity.notFound().build();
    }
}
