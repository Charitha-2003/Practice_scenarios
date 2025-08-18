package com.smartcity.userservice.web;

import com.smartcity.userservice.model.AppUser;
import com.smartcity.userservice.repo.UserRepo;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserRepo repo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserController(UserRepo repo){this.repo=repo;}

    @PostMapping
    public AppUser create(@RequestBody Map<String, String> body){
        AppUser u = new AppUser();
        u.setEmail(body.get("email"));
        u.setName(body.get("name"));
        u.setPassword(encoder.encode(body.get("password")));
        return repo.save(u);
    }

    @GetMapping("/me")
    public Object me(Principal principal){
        return principal==null? Map.of("anonymous", true): Map.of("name", principal.getName());
    }
}
