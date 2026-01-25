package com.code.demo.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name ="reviews")
@Data

public class Review {

    @Id

    private Long id;
    private Long submissionId;
    private String reviewer;
    private String decision;

    private LocalDateTime createdAt = LocalDateTime.now();






}
