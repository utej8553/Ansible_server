package com.example.bitlabbackend.Dto;

import lombok.Data;

@Data
public class HdlRequest {
    private String language;
    private String filename;
    private String code;
}