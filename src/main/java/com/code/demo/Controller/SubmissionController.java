package com.code.demo.Controller;

import com.code.demo.Entity.Submission;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/submission")
public class SubmissionController {

    private final SubmissionService service;

    public SubmissionController(SubmissionService service) {
        this.service = service;
    }

    @PostMapping("/text")
    public Submission submitText(@RequestBody Submission submission) {
        return service.submitText(submission);
    }




    @PostMapping(value ="/file", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Submission submitFile() throws IOException {
        return service.submitFile(title,language,file,userId);

    }


    @GetMapping("/{id}")
    public Submission get(@PathVariable Long id) {
        return service.findById(id).orElseThrow();
    }



}
