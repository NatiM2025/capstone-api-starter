package org.yearup.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Profile;
import org.yearup.models.User;
import org.yearup.service.ProfileService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/profile")
@CrossOrigin
@PreAuthorize("isAuthenticated()")
public class ProfileController {

    private final ProfileService profileService;
    private final UserService userService;
    @Autowired
    public ProfileController(ProfileService profileService, UserService userService){
        this.profileService = profileService;
        this.userService = userService;
    }
    // gat the logged in profile
    @GetMapping
    public Profile getProfile(Principal principal){
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        Profile profile = profileService.getByID(user.getId());
         if (profile == null){
             throw new ResponseStatusException(HttpStatus.NOT_FOUND);
         }
         return profile;
    }
// update the logged in profile
    @PutMapping
    public Profile updateProfile(Principal principal, @RequestBody Profile profile){
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        Profile updated = profileService.update(user.getId(),profile);
         if (updated == null){
             throw new ResponseStatusException(HttpStatus.NOT_FOUND);
         }
         return  updated;
    }
}
