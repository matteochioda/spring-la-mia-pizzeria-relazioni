package org.lessons.spring_la_mia_pizzeria_crud.controller;

import java.util.List;
import java.util.Optional;

import org.lessons.spring_la_mia_pizzeria_crud.model.OffertaSpeciale;
import org.lessons.spring_la_mia_pizzeria_crud.model.Pizza;
import org.lessons.spring_la_mia_pizzeria_crud.repository.IngredienteRepository;
import org.lessons.spring_la_mia_pizzeria_crud.repository.OffertaSpecialeRepository;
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

    @Autowired
    private OffertaSpecialeRepository offertaSpecialeRepository;

    @Autowired
    private IngredienteRepository ingredienteRepository;

    PizzaController(OffertaSpecialeRepository offertaSpecialeRepository) {
        this.offertaSpecialeRepository = offertaSpecialeRepository;
    }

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

    @GetMapping("/pizze/show/{id}")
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
        model.addAttribute("listaIngredienti", ingredienteRepository.findAll());
        model.addAttribute("pizza", new Pizza());
        return "pizze/create";
    }

    @PostMapping("/pizze/create")
    public String save(@Valid @ModelAttribute("pizza") Pizza formPizza, BindingResult bindingResult, RedirectAttributes redirectAttributes, Model model){
        Optional<Pizza> optPizza = repository.findByNome(formPizza.getNome());
        if (optPizza.isPresent()) {
            bindingResult.addError(new ObjectError("nome", "La pizza è già presente"));
        } 

        if (bindingResult.hasErrors()) {
            model.addAttribute("listaIngredienti", ingredienteRepository.findAll());
            return "/pizze/create";
        }

        repository.save(formPizza);
        redirectAttributes.addFlashAttribute("successMessage", "La pizza è stata aggiunta con successo alla lista!");
    
        return "redirect:/pizze";
    }


    @GetMapping("/pizze/edit/{id}")
    public String edit(@PathVariable("id") Integer id, Model model) {
        Optional<Pizza> optPizza = repository.findById(id);
        Pizza pizza = optPizza.get();
        model.addAttribute("pizza", pizza);
        // Metodo più sintetico ↓
        // model.addAttribute("pizza", repository.findById(id).get());
        model.addAttribute("listaIngredienti", ingredienteRepository.findAll());
        return "/pizze/edit";
    }

    @PostMapping("/pizze/edit/{id}")
    public String update(@Valid @ModelAttribute("pizza") Pizza formPizza, BindingResult bindingResult, Model model){

        Pizza oldPizza = repository.findById(formPizza.getId()).get();

        if (!oldPizza.getNome().equals(formPizza.getNome())) {
            bindingResult.addError(new ObjectError("nome", "Il nome non può essere modificato"));
        }

        if (!oldPizza.getDescrizione().equals(formPizza.getDescrizione())) {
            bindingResult.addError(new ObjectError("descrizione", "La descrizione non può essere modificata"));
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("listaIngredienti", ingredienteRepository.findAll());
            return "/pizze/edit";
        }

        repository.save(formPizza);
    
        return "redirect:/pizze";
    }

    @PostMapping("/pizze/delete/{id}")
    public String delete(@PathVariable("id") Integer id){

        Pizza pizza = repository.findById(id).get();
        for (OffertaSpeciale offertaSpecialeDaEliminare : pizza.getOffertaSpeciale()) {
            offertaSpecialeRepository.delete(offertaSpecialeDaEliminare);
        }

        repository.deleteById(id);
    
        return "redirect:/pizze";
    }
    

    @GetMapping("/pizze/{id}/offertaSpeciale")
    public String offertaSpeciale(@PathVariable("id") Integer id, Model model) {
        OffertaSpeciale offertaSpeciale = new OffertaSpeciale();
        offertaSpeciale.setPizza(repository.findById(id).get());

        model.addAttribute("offertaSpeciale", offertaSpeciale);
        // creazione nuovo prestito
        model.addAttribute("editMode", false);
        return "/offerteSpeciali/edit";
    }
    

}
