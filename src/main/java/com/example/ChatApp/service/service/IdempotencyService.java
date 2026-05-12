package com.example.ChatApp.service.service;

public interface IdempotencyService {

    boolean exists(String key);

    void save(String key, String response);
}
