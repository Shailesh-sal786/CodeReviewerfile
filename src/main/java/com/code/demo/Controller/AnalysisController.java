package com.code.demo.Controller;


import com.code.demo.Entity.AnalysisResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/analysis")

public class AnalysisController {


    private final AnalysisService service;

    public AnalysisController(AnalysisService service) {
        this.service = service;
    }
    @GetMapping("/{submissionId}")
    public List<AnalysisResult> get(@PathVariable Long submissionId) {
        return service.findBySubmissionId(submissionId);
    }
}

