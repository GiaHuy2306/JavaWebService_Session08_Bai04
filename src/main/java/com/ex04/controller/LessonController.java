package com.ex04.controller;

import com.ex04.service.LessonService;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lessons")
@Validated
@RequiredArgsConstructor
public class LessonController {

    private final LessonService service;

    @GetMapping("/watch")
    public ResponseEntity<?> watchLesson(

            @RequestHeader("X-User")
            String username,

            @RequestParam
            @Min(value = 1,
                    message = "Lesson ID must be >= 1")
            Long lessonId
    ) {

        String url = service.watchLesson(
                lessonId,
                username
        );

        return ResponseEntity.ok(url);
    }
}
