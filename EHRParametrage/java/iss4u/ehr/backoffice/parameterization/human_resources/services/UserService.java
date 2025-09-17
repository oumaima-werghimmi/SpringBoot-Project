package iss4u.ehr.backoffice.parameterization.human_resources.services;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.User;

import java.util.List;

public interface UserService {
    List<User> retrieveUsers();
}
