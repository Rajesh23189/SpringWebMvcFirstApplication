package com.rajesh.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class FirstController {

    @RequestMapping("/welcome")
    public ModelAndView displaySomeResponce()
    {
        ModelAndView mav = new ModelAndView();
        mav.addObject("message","Hello! Welcome To Our First Web App");
        mav.setViewName("index");
        return mav;
    }
}
