package com.example.demo.service;

import com.example.demo.model.dto.CourseDTO;
import java.util.List;

public interface CourseService {

    CourseDTO create(CourseDTO dto);

    CourseDTO getById(Long id);

    List<CourseDTO> getAll();

    CourseDTO update(Long id, CourseDTO dto);

    void delete(Long id);
}
