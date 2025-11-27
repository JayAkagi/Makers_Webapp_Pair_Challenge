package com.makers.makersbnb.controller;

import com.makers.makersbnb.model.Space;
import com.makers.makersbnb.repository.SpaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

@Controller
public class SpacesController {

    @Autowired
    SpaceRepository spaceRepository;

    @GetMapping("/spaces")
    public ModelAndView mySpaces(){
        ModelAndView modelAndView = new ModelAndView("/SpacesPage");
        Iterable<Space> allSpaces = spaceRepository.findAllByOrderByNameAsc();
        modelAndView.addObject("allSpaces", allSpaces);
        return modelAndView;
    }

    @GetMapping("/spaces/new")
    public ModelAndView newSpaceForm(){
        Space space = new Space();
        ModelAndView newSpaceForm = new ModelAndView("spaces/new");
        newSpaceForm.addObject("space", space);
        return newSpaceForm;
    }

    @PostMapping("/spaces")
    public RedirectView create(Space space){
        spaceRepository.save(space);
        return new RedirectView("/spaces");
    }
}
