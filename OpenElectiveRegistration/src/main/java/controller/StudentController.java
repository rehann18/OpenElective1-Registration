package com.oe.registration.controller;

import com.oe.registration.model.Course;
import com.oe.registration.model.StudentRegistrationView;
import com.oe.registration.model.User;
import com.oe.registration.service.CourseService;
import com.oe.registration.service.RegistrationService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/student")
public class StudentController {

    private final CourseService courseService;
    private final RegistrationService registrationService;

    public StudentController(CourseService courseService, RegistrationService registrationService) {
        this.courseService = courseService;
        this.registrationService = registrationService;
    }

    private User getAuthenticatedStudent(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user != null && "STUDENT".equalsIgnoreCase(user.getRole())) {
            return user;
        }
        return null;
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User student = getAuthenticatedStudent(session);
        if (student == null) return "redirect:/login";
        model.addAttribute("username", student.getUsername());
        return "studentDashboard";
    }

    @GetMapping("/courses")
    public String viewCourses(HttpSession session, Model model) {
        User student = getAuthenticatedStudent(session);
        if (student == null) return "redirect:/login";

        List<Course> courses = courseService.getAllCourses();
        model.addAttribute("courses", courses);
        return "courses";
    }

    @GetMapping("/course-details")
    public String courseDetails(@RequestParam("id") int courseId, HttpSession session, Model model) {
        User student = getAuthenticatedStudent(session);
        if (student == null) return "redirect:/login";

        Course course = courseService.getCourseById(courseId);
        if (course == null) {
            return "redirect:/student/courses";
        }
        model.addAttribute("course", course);
        return "courseDetails";
    }

    @PostMapping("/register")
    public String registerCourse(@RequestParam("courseId") int courseId,
                                 HttpSession session,
                                 Model model) {
        User student = getAuthenticatedStudent(session);
        if (student == null) return "redirect:/login";

        String result = registrationService.registerCourse(student.getUserId(), courseId);
        if ("SUCCESS".equals(result)) {
            model.addAttribute("successMessage", "Registration Successful!");
            return "registrationSuccess";
        } else {
            Course course = courseService.getCourseById(courseId);
            model.addAttribute("course", course);
            model.addAttribute("errorMessage", result);
            return "courseDetails";
        }
    }

    @GetMapping("/my-registration")
    public String myRegistration(HttpSession session, Model model) {
        User student = getAuthenticatedStudent(session);
        if (student == null) return "redirect:/login";

        StudentRegistrationView reg = registrationService.getRegistrationForStudent(student.getUserId());
        model.addAttribute("registration", reg);
        return "myRegistration";
    }

    @PostMapping("/cancel-registration")
    public String cancelRegistration(@RequestParam("registrationId") int registrationId,
                                     @RequestParam("courseId") int courseId,
                                     HttpSession session) {
        User student = getAuthenticatedStudent(session);
        if (student == null) return "redirect:/login";

        registrationService.cancelRegistration(student.getUserId(), registrationId, courseId);
        return "redirect:/student/my-registration?cancelled=true";
    }
}