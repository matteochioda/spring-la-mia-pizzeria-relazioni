package org.lessons.spring_la_mia_pizzeria_crud.controller;

import org.lessons.spring_la_mia_pizzeria_crud.model.OffertaSpeciale;
import org.lessons.spring_la_mia_pizzeria_crud.repository.OffertaSpecialeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.validation.Valid;





@Controller
@RequestMapping("/offertaSpeciale")
public class OffertaSpecialeController {

    @Autowired
    private OffertaSpecialeRepository repository;

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("offertaSpeciale") OffertaSpeciale offertaSpeciale, BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "offerteSpeciali/edit";
        }
        
        repository.save(offertaSpeciale);
        return "redirect:/pizze/" + offertaSpeciale.getPizza().getId();
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Integer id, Model model) {
        OffertaSpeciale offertaSpeciale = repository.findById(id).get();
        model.addAttribute("editMode", true);
        model.addAttribute("offertaSpeciale", offertaSpeciale);
        return "/offerteSpeciali/edit";
    }

    @PostMapping("/edit/{id}")
    public String update(@Valid @ModelAttribute("offertaSpeciale") OffertaSpeciale offertaSpeciale, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("editMode", true);
            return "/offerteSpeciali/edit";
        }
        repository.save(offertaSpeciale);
        return "redirect:/pizze/" + offertaSpeciale.getPizza().getId();
    }
    
    
    
    

}
