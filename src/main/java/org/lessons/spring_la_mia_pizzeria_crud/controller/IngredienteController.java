package org.lessons.spring_la_mia_pizzeria_crud.controller;

import org.lessons.spring_la_mia_pizzeria_crud.model.Ingrediente;
import org.lessons.spring_la_mia_pizzeria_crud.model.Pizza;
import org.lessons.spring_la_mia_pizzeria_crud.repository.IngredienteRepository;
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

import jakarta.validation.Valid;




@Controller
@RequestMapping("/ingredienti")
public class IngredienteController {

    @Autowired
    private IngredienteRepository repository;
    
    @GetMapping()
    public String index(Model model) {
        model.addAttribute("list", repository.findAll());
        model.addAttribute("ingredienteObj", new Ingrediente());
        return "ingredienti/index";
    }

    @PostMapping("/create")
    public String postMethodName(@Valid @ModelAttribute("ingredienteObj") Ingrediente ingrediente, BindingResult bindingResult, Model model) {
        Ingrediente ing = repository.findByNomeIngrediente(ingrediente.getNomeIngrediente());
        if (ing == null) {
            
        } else {
            bindingResult.addError(new ObjectError("ingrediente", "L'ingrediente esiste già"));
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("list", repository.findAll());
            model.addAttribute("ingredienteObj", new Ingrediente());
            return "ingredienti/index";
        }
        repository.save(ingrediente);
        return "redirect:/ingredienti";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, Model model) {
        Ingrediente ing = repository.findById(id).get();
        for (Pizza pizza : ing.getPizze()) {
            pizza.getIngredienti().remove(ing);
        }
        repository.deleteById(id);
        return "redirect:/ingredienti";
    }
    

    
    
}
