package com.mvc402;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Controller1 {

    @RequestMapping("/eat3/{num}/{name}")
    public String eat3(@PathVariable("num")Integer num,
                       @PathVariable("name")String name,
                       Model model) {
        model.addAttribute("name", num);
        model.addAttribute("name", name);
        System.out.println("num:"+num+" "+name);
        return "eat2";
    }

    @RequestMapping("/eat2")
    public String eat2(String name,String sex, Model model) {
        model.addAttribute("name", name);
        model.addAttribute("sex", sex);
        System.out.println("eat:"+name+"sex:"+sex);
        return "eat2";
    }


    @RequestMapping("/eat")
    public String eat(String name, Model model) {
        model.addAttribute("name", name);
        System.out.println("欢迎来到eat"+name);
        return "eat";
    }

    @RequestMapping("/show")
    public String show(){
        System.out.println("我来到了MVC333333333333");
        return "index2";
    }
    @RequestMapping("/show2")
    public String index2(){
        System.out.println("孙悟空到此二游2222222222");
        return "index3";
    }
}
