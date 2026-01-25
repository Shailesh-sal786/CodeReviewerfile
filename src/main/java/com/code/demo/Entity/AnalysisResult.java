package com.code.demo.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name ="analysis_results")
@Data
public class AnalysisResult {

    @Id
    @GeneratedValue
    private Long id;

    private Long submissionId;

    private String type; // syntax , bug, inndex

    private String message;






}
