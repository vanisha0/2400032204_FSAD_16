package com.university.courses.controller;

import com.university.courses.exception.CourseNotFoundException;
import com.university.courses.model.Course;
import com.university.courses.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    // GET /courses  →  fetch all courses
    @GetMapping
    public ResponseEntity<?> getAllCourses() {
        List<Course> courses = courseService.getAllCourses();

        if (courses.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(buildMessage("No courses available at the moment."));
        }

        return ResponseEntity.ok(courses);
    }

    // GET /courses/{id}  →  fetch a single course by id
    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable int id) {
        try {
            Course course = courseService.getCourseById(id);
            return ResponseEntity.ok(course);
        } catch (CourseNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(buildMessage(ex.getMessage()));
        }
    }

    // POST /courses  →  add a new course
    @PostMapping
    public ResponseEntity<?> addCourse(@Valid @RequestBody Course course) {
        try {
            Course saved = courseService.addCourse(course);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(buildMessage("Failed to add course: " + ex.getMessage()));
        }
    }

    // PUT /courses/{id}  →  update an existing course
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable int id,
                                          @Valid @RequestBody Course course) {
        try {
            Course updated = courseService.updateCourse(id, course);
            return ResponseEntity.ok(updated);
        } catch (CourseNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(buildMessage(ex.getMessage()));
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(buildMessage("Update failed: " + ex.getMessage()));
        }
    }

    // DELETE /courses/{id}  →  remove a course
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable int id) {
        try {
            courseService.deleteCourse(id);
            return ResponseEntity.ok(buildMessage("Course with id " + id + " deleted successfully."));
        } catch (CourseNotFoundException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(buildMessage(ex.getMessage()));
        }
    }

    // GET /courses/search/{title}  →  search courses by title keyword
    @GetMapping("/search/{title}")
    public ResponseEntity<?> searchByTitle(@PathVariable String title) {
        if (title == null || title.trim().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(buildMessage("Search title cannot be blank."));
        }

        List<Course> results = courseService.searchByTitle(title);

        if (results.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(buildMessage("No courses found matching title: " + title));
        }

        return ResponseEntity.ok(results);
    }

    // small helper so all error/success messages have the same JSON shape
    private Map<String, String> buildMessage(String msg) {
        Map<String, String> response = new HashMap<>();
        response.put("message", msg);
        return response;
    }
}
