package com.fitness.activityService.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Service
@RequiredArgsConstructor

public class UserValidationService {
    private final WebClient userServiceWebclient;

    public boolean validateUser(String id){
        try{
            return userServiceWebclient.get()
                    .uri("/api/users/{id}/validate",id)
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();

        }
        catch (WebClientResponseException e){
            e.printStackTrace();
        }
        return false;
    }
}
