package com.example.bitlabbackend.Entity;


import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Build {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String type;
    private String filename;
    private String status;
    private LocalDateTime timestamp;

    @ManyToOne
    private User user;
}
