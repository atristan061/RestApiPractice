package org.example.restapipractice.Controllers;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.restapipractice.Entity.User;
import org.example.restapipractice.Service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.IOException;

;


@Controller
@RequestMapping
public class LoginController {

    private UserService userService;
    private static final Logger logger= LoggerFactory.getLogger(LoginController.class);

    @Autowired
    public LoginController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/login")
    public String showLoginForm () {
        return "login";
    }

    @PostMapping("/login")
    public String loginPost(Model model, HttpServletRequest request, HttpServletResponse response) throws IOException {


        String email = request.getParameter("emailAddress");
        String password = request.getParameter("password");

        boolean exists = userService.getUserByEmail(email, password);

        if (!exists) {
            model.addAttribute("loginError", "Invalid username or password");
            return "login";
        }
        else {
            HttpSession sesh = request.getSession();
            User user = userService.getUserByEmail(email);

             sesh.setAttribute("username", user.getUserName());
             sesh.setAttribute("role", user.getRole());
             sesh.setAttribute("guest", false);
             sesh.setAttribute("userId", user.getId());
            response.setStatus(200);
            sesh.setMaxInactiveInterval(60*60*30);
            logger.info("User confirmed");
            System.out.println("Username: " + sesh.getAttribute("username"));

            return "redirect:/dashboard";
        }

    }

    @PostMapping("/logout")
    public String logoutPost(HttpServletRequest request) {

        HttpSession sesh = request.getSession(false);
//        System.out.println("Session logout: " + serv.getServletInfo());

        if (sesh != null)
            sesh.invalidate();

        return "redirect:/";

    }
}




