package com.example.ChatApp.service.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;


@Getter
@Setter
public class UserAuthDTO {
    private UUID publicId;
    private String fullName;
}
