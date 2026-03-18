package com.lab.springSecurity;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

@RestController
@EnableMethodSecurity
public class AppController {

    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    @GetMapping("/contacts")                        // for both user and admin
    public ResponseEntity<String> getAllContacts() {
        return new ResponseEntity<>("Get all contacts", HttpStatus.OK);
    }


    @GetMapping("/contacts/public/info")         // for all no authentication
    public ResponseEntity<String> getAllPublicContacts() {
        return new ResponseEntity<>("Get all public contacts", HttpStatus.OK);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/contacts")         // for admin
    public ResponseEntity<String> postContact() {
        return new ResponseEntity<>("Posted", HttpStatus.OK);
    }


    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/contacts/{id}")         // for admin
    public ResponseEntity<String> postContact(@PathVariable Long id) {
        return new ResponseEntity<>("Deleted " +id + "Successfully", HttpStatus.OK);
    }

}
