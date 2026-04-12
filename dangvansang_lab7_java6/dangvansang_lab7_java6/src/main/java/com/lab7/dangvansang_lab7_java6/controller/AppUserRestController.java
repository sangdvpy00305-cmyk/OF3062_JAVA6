package com.lab7.dangvansang_lab7_java6.controller;

import com.lab7.dangvansang_lab7_java6.model.AppUser;
import com.lab7.dangvansang_lab7_java6.repository.AppUserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class AppUserRestController {

    private final AppUserRepository appUserRepository;

    public AppUserRestController(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    @GetMapping
    public List<AppUser> findAll() {
        return appUserRepository.findAll();
    }

    @GetMapping("/{username}")
    public AppUser findById(@PathVariable String username) {
        return appUserRepository.findById(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy người dùng"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AppUser create(@Valid @RequestBody AppUser appUser) {
        if (appUserRepository.existsById(appUser.getUsername())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tên đăng nhập đã tồn tại");
        }
        return appUserRepository.save(appUser);
    }

    @PutMapping("/{username}")
    public AppUser update(@PathVariable String username, @Valid @RequestBody AppUser appUser) {
        if (!appUserRepository.existsById(username)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy người dùng");
        }
        appUser.setUsername(username);
        return appUserRepository.save(appUser);
    }

    @DeleteMapping("/{username}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String username) {
        if (!appUserRepository.existsById(username)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy người dùng");
        }
        appUserRepository.deleteById(username);
    }
}
