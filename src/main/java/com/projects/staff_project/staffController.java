package com.projects.staff_project;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.UUID;


@Controller
public class staffController {
    private boolean isValidSalary(double salary) {
        return salary > 7000;
    }

    private boolean isValidText(String text) {
        return text.matches("^[\\p{L} ]+$");
    }

    List<Staff> staffList = staffFileService.readStaff();


    @GetMapping("/staffDetails")
    public String showStaffDetails(Model model) {

        model.addAttribute("staffList", staffList);

        return "staffDetails";
    }

    @GetMapping("/homePage")
    public String home() {
        return "homePage";
    }


    @GetMapping("/addNewStaff")
    public String showAddForm() {

        return "addNewStaff";
    }

    @PostMapping("/addStaff")
    public String addStaff(
            @RequestParam String staffName,
            @RequestParam String staffTitle,
            @RequestParam double staffSalary,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        if (!isValidSalary(staffSalary)) {


            model.addAttribute("error","Salary must be greater than 7000");

            return "addNewStaff";
        }
        if (!isValidText(staffName) ||
                !isValidText(staffTitle)) {

            model.addAttribute(
                    "error",
                    "Name and Title must contain letters only"
            );

            return "addNewStaff";
        }


            String generatedId = UUID.randomUUID().toString();

        Staff newstaff = new Staff(generatedId, staffName, staffTitle, staffSalary);

        staffList.add(newstaff);
        redirectAttributes.addFlashAttribute(
                "success",
                "Staff Added Successfully ✔"
        );
        model.addAttribute(
                "error",
                "Salary must be greater than 7000"
        );

        staffFileService.saveStaff(staffList);
        return "redirect:/homePage";
    }




    @GetMapping("/updateStaff/{id}")
    public String showUpdatePage(@PathVariable String id, Model model) {

        Staff found = null;

        for (Staff s : staffList) {
            if (s.getId().equals(id)) {
                found = s;
                break;
            }
        }
        if (found == null) {

            return "redirect:/updateStaff/" + id;
        }


        model.addAttribute("staff", found);


        return "updateStaff";
    }


    @GetMapping("/updatePage")
    public String updatePage(Model model) {

        model.addAttribute("staffList", staffList);

        return "updatePage";
    }

    @GetMapping("/deleteStaff/{id}")
    public String deleteStaff(@PathVariable String id, RedirectAttributes redirectAttributes) {

        staffList.removeIf(staff -> staff.getId().equals(id));

        staffFileService.saveStaff(staffList);
        redirectAttributes.addFlashAttribute(
                "success",
                "Staff Deleted Successfully ✔"
        );

        return "redirect:/homePage";
    }

    @PostMapping("/saveUpdate")
    public String saveUpdate(
            @RequestParam String id,
            @RequestParam String staffName,
            @RequestParam String staffTitle,
            @RequestParam double staffSalary,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        if (!isValidSalary(staffSalary)) {

            model.addAttribute("error",
                    "Salary must be greater than 7000");

            Staff staff = new Staff(id, staffName, staffTitle, staffSalary);
            model.addAttribute("staff", staff);

            return "updateStaff";
        }
        if (!isValidText(staffName) || !isValidText(staffTitle)) {

            model.addAttribute(
                    "error",
                    "Name and Title must contain letters only"
            );

            Staff staff = new Staff(
                    id,
                    staffName,
                    staffTitle,
                    staffSalary
            );

            model.addAttribute("staff", staff);

            return "updateStaff";
        }

        for (Staff s : staffList) {

            if (s.getId().equals(id)) {

                s.setStaffName(staffName);
                s.setStaffTitle(staffTitle);
                s.setStaffSalary(staffSalary);

                break;
            }
        }
        staffFileService.saveStaff(staffList);
        redirectAttributes.addFlashAttribute(
                "success",
                "Staff Updated Successfully ✔"
        );
        return "redirect:/homePage";
    }

    @GetMapping("/")
    public String loginPage() {
        return "login";
    }


    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session,RedirectAttributes redirectAttributes) {

        if (username.equals("admin") && password.equals("1234")) {

            session.setAttribute("role", "ADMIN");
            redirectAttributes.addFlashAttribute(
                    "info",
                    "Welcome Admin 👋"
            );
            return "redirect:/homePage";
        }

        session.setAttribute("role", "USER");

        return "redirect:/";
    }


    @GetMapping("/updatePage/{id}")
    public String showUpdatePage(@PathVariable String id,
                                 Model model,
                                 HttpSession session) {

        String role = (String) session.getAttribute("role");

        if (!"ADMIN".equals(role)) {
            return "redirect:/staffDetails";
        }

        Staff found = null;

        for (Staff s : staffList) {
            if (s.getId().equals(id)) {
                found = s;
                break;
            }
        }

        if (found == null) {
            return "redirect:/updateStaff";
        }

        model.addAttribute("staff", found);

        return "updateStaff";
    }
}
