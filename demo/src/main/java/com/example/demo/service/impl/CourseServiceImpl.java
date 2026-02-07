package com.example.demo.service.impl;

import com.example.demo.model.dto.CourseDTO;
import com.example.demo.model.entity.Course;
import com.example.demo.repository.CourseRepository;
import com.example.demo.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public CourseDTO create(CourseDTO dto) {
        Course course = Course.builder()
                .title(dto.getTitle())
                .instructor(dto.getInstructor())
                .hours(dto.getHours())
                .price(dto.getPrice())
                .online(dto.isOnline())
                .build();

        course = courseRepository.save(course);
        return mapToDTO(course);
    }

    @Override
    public CourseDTO getById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        return mapToDTO(course);
    }

    @Override
    public List<CourseDTO> getAll() {
        return courseRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public CourseDTO update(Long id, CourseDTO dto) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.setTitle(dto.getTitle());
        course.setInstructor(dto.getInstructor());
        course.setHours(dto.getHours());
        course.setPrice(dto.getPrice());
        course.setOnline(dto.isOnline());

        course = courseRepository.save(course);
        return mapToDTO(course);
    }

    @Override
    public void delete(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        courseRepository.delete(course);
    }

    private CourseDTO mapToDTO(Course course) {
        return CourseDTO.builder()
                .id(course.getId())
                .title(course.getTitle())
                .instructor(course.getInstructor())
                .hours(course.getHours())
                .price(course.getPrice())
                .online(course.isOnline())
                .build();
    }
}
