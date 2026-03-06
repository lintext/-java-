package com.mvc402;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
public class UsersController {

        @RequestMapping("/loginController")
        public String login(String username,String password,Model model) {
            if (username.equals("admin")&& password.equals("88888888")){
                return "success";
            }else {
                model.addAttribute("error","错误");
                return "login";
            }
           // System.out.println("loginController");
           // return "";
        }
    }
