package org.lessons.spring_la_mia_pizzeria_crud.controller;

import java.util.List;
import java.util.Optional;

import org.lessons.spring_la_mia_pizzeria_crud.model.Pizza;
import org.lessons.spring_la_mia_pizzeria_crud.repository.PizzaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;


@Controller
@RequestMapping("/")
public class PizzaController {

    @Autowired
    private PizzaRepository repository;

    @GetMapping("/navbar")
    public String navbar() {
        return "navbar";
    }

    @GetMapping("/pizze")
    public String index(@RequestParam(name="keyword", required=false) String keyword, Model model) {
        List<Pizza> risultato = null;
        if (keyword == null || keyword.isBlank()) {
            risultato = repository.findAll();
        } else {
            risultato = repository.findByDescrizioneContainingIgnoreCase(keyword);
        }
        model.addAttribute("lista", risultato);
        return "pizze/index";
    }

    @GetMapping("/pizze/{id}")
    public String show(@PathVariable("id") int id, Model model) {
        Optional<Pizza> optionalPizza = repository.findById(id);
        if (optionalPizza.isPresent()) {
            model.addAttribute("pizza", optionalPizza.get());
            model.addAttribute("empty", false);
        } else {
            model.addAttribute("empty", true);
        }
        
        return "pizze/show";
    }

    @GetMapping("pizze/create")
    public String create(Model model){
        model.addAttribute("pizza", new Pizza());
        return "pizze/create";
    }

    @PostMapping("/pizze")
    public String save(@Valid @ModelAttribute("pizza") Pizza formPizza, BindingResult bindingResult, RedirectAttributes redirectAttributes){
        Optional<Pizza> optPizza = repository.findByNome(formPizza.getNome());
        if (optPizza.isPresent()) {
            bindingResult.addError(new ObjectError("nome", "La pizza è già presente"));
        } 

        if (bindingResult.hasErrors()) {
            return "/pizze/create";
        }

        repository.save(formPizza);
        redirectAttributes.addFlashAttribute("successMessage", "La pizza è stata aggiunta con successo alla lista!");
    
        return "redirect:/pizze";
    }

}
