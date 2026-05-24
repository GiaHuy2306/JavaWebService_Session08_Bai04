package com.ex04.service;

import com.ex04.exception.AccessDeniedException;
import com.ex04.exception.ResourceNotFoundException;
import com.ex04.model.entity.LessonVideo;
import com.ex04.repository.LessonVideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {

    private final LessonVideoRepository lessonVideoRepository;

    @Override
    public String watchLesson(Long lessonVideoId, String username) {

        LessonVideo lessonVideo = lessonVideoRepository.findById(lessonVideoId)
                .orElseThrow(() -> new ResourceNotFoundException("LessonVideo not found with id: " + lessonVideoId));

        if(!lessonVideo.getIsFree()){
            boolean purchase = checkPurchased(username, lessonVideo.getCourseId());
            if(!purchase){
                throw new AccessDeniedException("You have not purchased this course yet");
            }
        }

        return lessonVideo.getVideoUrl();
    }

    private boolean checkPurchased(
            String username,
            Long courseId) {

        return false;
    }
}
