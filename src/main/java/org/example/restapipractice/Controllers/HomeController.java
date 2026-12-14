package org.example.restapipractice.Controllers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping
public class HomeController {


    // Will keep this page as a main entry point for actions, anti-separation of concerns, initially
    @GetMapping("/")
    public String home(Model model, HttpSession sesh, HttpServletRequest req) {

//        sesh.invalidate();

//        model.addAttribute();
        return "home";
    }

    @PostMapping("/guest")
    public String continueAsGuest(HttpServletRequest req, HttpSession sesh) {

//        String guest = req.changeSessionId()
            //req.getSession();
            sesh.setAttribute("guest", true);
            sesh.removeAttribute("username");
            sesh.removeAttribute("userId");



        return "redirect:/dashboard";
    }


}
