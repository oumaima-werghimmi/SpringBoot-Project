package iss4u.ehr.backoffice.parameterization.human_resources.controllers;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.User;
import iss4u.ehr.backoffice.parameterization.human_resources.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.retrieveUsers();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }
}
