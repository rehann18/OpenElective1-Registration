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
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final CourseService courseService;
    private final RegistrationService registrationService;

    public AdminController(CourseService courseService, RegistrationService registrationService) {
        this.courseService = courseService;
        this.registrationService = registrationService;
    }

    private User getAuthenticatedAdmin(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user != null && "ADMIN".equalsIgnoreCase(user.getRole())) {
            return user;
        }
        return null;
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        User admin = getAuthenticatedAdmin(session);
        if (admin == null) return "redirect:/login";
        model.addAttribute("username", admin.getUsername());
        return "adminDashboard";
    }

    @GetMapping("/courses")
    public String viewCourses(HttpSession session, Model model) {
        User admin = getAuthenticatedAdmin(session);
        if (admin == null) return "redirect:/login";

        List<Course> courses = courseService.getAllCourses();
        model.addAttribute("courses", courses);
        return "adminCourses";
    }

    @GetMapping("/add-course")
    public String showAddCourseForm(HttpSession session) {
        User admin = getAuthenticatedAdmin(session);
        if (admin == null) return "redirect:/login";
        return "addCourse";
    }

    @PostMapping("/add-course")
    public String processAddCourse(@ModelAttribute Course course, HttpSession session, Model model) {
        User admin = getAuthenticatedAdmin(session);
        if (admin == null) return "redirect:/login";

        boolean success = courseService.addCourse(course);
        if (success) {
            return "redirect:/admin/courses?added=true";
        } else {
            model.addAttribute("error", "Failed to add course. Course code may already exist.");
            return "addCourse";
        }
    }

    @GetMapping("/update-course")
    public String showUpdateForm(@RequestParam("id") int courseId, HttpSession session, Model model) {
        User admin = getAuthenticatedAdmin(session);
        if (admin == null) return "redirect:/login";

        Course course = courseService.getCourseById(courseId);
        if (course == null) return "redirect:/admin/courses";

        model.addAttribute("course", course);
        return "updateCourse";
    }

    @PostMapping("/update-course")
    public String processUpdateCourse(@ModelAttribute Course course, HttpSession session, Model model) {
        User admin = getAuthenticatedAdmin(session);
        if (admin == null) return "redirect:/login";

        boolean success = courseService.updateCourse(course);
        if (success) {
            return "redirect:/admin/courses?updated=true";
        } else {
            model.addAttribute("error", "Failed to update course.");
            model.addAttribute("course", course);
            return "updateCourse";
        }
    }

    @PostMapping("/delete-course")
    public String deleteCourse(@RequestParam("id") int courseId, HttpSession session) {
        User admin = getAuthenticatedAdmin(session);
        if (admin == null) return "redirect:/login";

        // Safety check: verify if any students are registered in this course
        int activeRegistrations = registrationService.getRegistrationCountForCourse(courseId);
        if (activeRegistrations > 0) {
            return "redirect:/admin/courses?error=hasRegistrations";
        }

        courseService.deleteCourse(courseId);
        return "redirect:/admin/courses?deleted=true";
    }

    @GetMapping("/students")
    public String viewRegisteredStudents(HttpSession session, Model model) {
        User admin = getAuthenticatedAdmin(session);
        if (admin == null) return "redirect:/login";

        List<StudentRegistrationView> registrations = registrationService.getAllRegistrations();
        model.addAttribute("registrations", registrations);
        return "registeredStudents";
    }
}