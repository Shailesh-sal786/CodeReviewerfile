package com.code.demo.Controller;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService service;

    public ReviewController(ReviewService service) {
        this.service = service;
    }



    @PostMapping("/{submissionId}")
    public void review(@PathVariable Long submissionId,
                       @RequestBody ReviewRequest request) {

        service.review(
                submissionId,
                request.getReviewer(),
                request.getDecision(),
                request.getComments()
        );
    }
}
