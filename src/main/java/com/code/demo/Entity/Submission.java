package com.code.demo.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name ="submissions")
@Data
public class Submission {

    @Id
    private Long id;

    private String title;
    private String language;

    @Lob
    private String code;

    private String fileName;
    private String fileSize;
    private String fileType;

    private String status;
    private Long userId;

    private LocalDateTime createdAt= LocalDateTime.now();




}
