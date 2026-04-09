package com.university.courses;

import com.university.courses.exception.CourseNotFoundException;
import com.university.courses.model.Course;
import com.university.courses.service.CourseService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CourseServiceTest {

    private CourseService courseService;

    @BeforeEach
    void setUp() {
        // fresh service before each test (comes pre-loaded with 3 sample courses)
        courseService = new CourseService();
    }

    @Test
    void testGetAllCourses_returnsPreloadedData() {
        List<Course> courses = courseService.getAllCourses();
        assertFalse(courses.isEmpty());
        assertEquals(3, courses.size());
    }

    @Test
    void testGetCourseById_validId() {
        Course course = courseService.getCourseById(1);
        assertNotNull(course);
        assertEquals("Java Programming", course.getTitle());
    }

    @Test
    void testGetCourseById_invalidId_throwsException() {
        assertThrows(CourseNotFoundException.class, () -> courseService.getCourseById(999));
    }

    @Test
    void testAddCourse_assignsIdCorrectly() {
        Course newCourse = new Course(0, "Cloud Computing", 6, 5999.0);
        Course saved = courseService.addCourse(newCourse);
        assertTrue(saved.getCourseId() > 0);
        assertEquals("Cloud Computing", saved.getTitle());
    }

    @Test
    void testUpdateCourse_success() {
        Course updated = new Course(0, "Java Advanced", 16, 6999.0);
        Course result = courseService.updateCourse(1, updated);
        assertEquals("Java Advanced", result.getTitle());
        assertEquals(1, result.getCourseId());
    }

    @Test
    void testUpdateCourse_notFound_throwsException() {
        Course dummy = new Course(0, "Test", 4, 999.0);
        assertThrows(CourseNotFoundException.class, () -> courseService.updateCourse(999, dummy));
    }

    @Test
    void testDeleteCourse_success() {
        courseService.deleteCourse(1);
        assertThrows(CourseNotFoundException.class, () -> courseService.getCourseById(1));
    }

    @Test
    void testSearchByTitle_partialMatch() {
        List<Course> results = courseService.searchByTitle("java");
        assertFalse(results.isEmpty());
        // should match "Java Programming"
        assertTrue(results.stream().anyMatch(c -> c.getTitle().equalsIgnoreCase("Java Programming")));
    }

    @Test
    void testSearchByTitle_noMatch_returnsEmptyList() {
        List<Course> results = courseService.searchByTitle("XYZ_DOES_NOT_EXIST");
        assertTrue(results.isEmpty());
    }
}
