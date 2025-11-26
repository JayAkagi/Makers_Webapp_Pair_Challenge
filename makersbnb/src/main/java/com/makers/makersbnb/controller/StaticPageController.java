package com.makers.makersbnb.controller;

import com.makers.makersbnb.model.Space;
import com.makers.makersbnb.repository.SpaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class StaticPageController {

    @Autowired
    SpaceRepository spaceRepository;

    @GetMapping
    public ModelAndView landingPage(){
        ModelAndView modelAndView = new ModelAndView("/LandingPage");
        Integer nSpaces = 100;
        Integer bookedSpace = Math.toIntExact(spaceRepository.count());
        String[] reviews = new String[] {"Awesome", "Nice", "Perfect"};

        modelAndView.addObject("nSpaces", nSpaces);
        modelAndView.addObject("reviews", reviews);
        modelAndView.addObject("bookingsLastweek", bookedSpace);

        return modelAndView;
    }

    @GetMapping("/contactus")
    public ModelAndView contactUs(){
        ModelAndView modelAndView = new ModelAndView("/ContactUsPage");
        return modelAndView;
    }

    @GetMapping("/termsandconditions")
    public ModelAndView termsAndCondition(){
        ModelAndView modelAndView = new ModelAndView("/TermsAndConditionsPage");
        String text = "Coming soon! In the meantime, please behave yourselves.";
        modelAndView.addObject("comingSoon", text);
        return modelAndView;
    }
    
}
