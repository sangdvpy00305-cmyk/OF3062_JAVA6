package com.java6.lab8.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class OnlineUserService {

    private final Set<String> users = ConcurrentHashMap.newKeySet();

    public void add(String username) {
        if (username != null && !username.isBlank()) {
            users.add(username.trim());
        }
    }

    public void remove(String username) {
        if (username != null && !username.isBlank()) {
            users.remove(username.trim());
        }
    }

    public List<String> getUsers() {
        List<String> sorted = new ArrayList<>(users);
        sorted.sort(String::compareToIgnoreCase);
        return sorted;
    }

    public String getUsersAsContent() {
        return String.join(", ", getUsers());
    }
}
