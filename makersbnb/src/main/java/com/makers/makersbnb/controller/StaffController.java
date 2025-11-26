package com.makers.makersbnb.controller;

import com.makers.makersbnb.model.Staff;
import com.makers.makersbnb.repository.SpaceRepository;
import com.makers.makersbnb.repository.StaffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

@RestController
public class StaffController {

//    @GetMapping("/team")
//    public ModelAndView index(){
//        return new ModelAndView("TeamsPage");
//    }

    @Autowired
    StaffRepository staffRepository;

    @GetMapping("/team")
    public ModelAndView teamPage(){
        ModelAndView modelAndView = new ModelAndView("/StaffPage");
        Iterable<Staff> allStaffs= staffRepository.findAll();
        modelAndView.addObject("allStaffs", allStaffs);
        return modelAndView;
    }
}
