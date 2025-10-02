package org.lessons.spring_la_mia_pizzeria_crud.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;

@Entity
public class OffertaSpeciale {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;
     
    @NotNull
    private LocalDate dataDiInizio;

    @NotNull
    private LocalDate dataDiFine;

    private String titolo;

    @ManyToOne
    @JoinColumn(name = "pizza_id", nullable=false)
    private Pizza pizza;



    public Integer getId() {
        return id;
    }

    public LocalDate getDataDiInizio() {
        return dataDiInizio;
    }

    public void setDataDiInizio(LocalDate dataDiInizio) {
        this.dataDiInizio = dataDiInizio;
    }

    public LocalDate getDataDiFine() {
        return dataDiFine;
    }

    public void setDataDiFine(LocalDate dataDiFine) {
        this.dataDiFine = dataDiFine;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public Pizza getPizza() {
        return pizza;
    }

    public void setPizza(Pizza pizza) {
        this.pizza = pizza;
    }

    
    
}
