package org.lessons.spring_la_mia_pizzeria_crud.model;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "pizze") 
public class Pizza {

    // ID
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    // NOME
    @NotNull
    @NotBlank(message = "Il nome della pizza è obbligatorio")
    @Size(max=20, message="Il nome della pizza è troppo lungo")
    private String nome;

    // DESCRIZIONE
    @NotNull
    @NotBlank(message = "La descrizione della pizza è obbligatoria")
    private String descrizione;

    // INGREDIENTI
    @ManyToMany
    @JoinTable(
        name = "pizza_ingredienti",
        joinColumns = @JoinColumn(name = "pizza_id"),
        inverseJoinColumns = @JoinColumn(name = "ingrediente_id")
    )
    private List<Ingrediente> ingredienti;

    // FOTO
    private String foto;

    // PREZZO
    @NotNull(message = "Il prezzo della pizza è obbligatorio")
    @Min(value=0)
    private double prezzo;

    // OFFERTA SPECIALE
    @OneToMany(mappedBy="pizza")
    private List<OffertaSpeciale> offertaSpeciale;



    // costruttore
    public Pizza() {
        this.nome = nome;
        this.descrizione = descrizione;
        this.foto = foto;
        this.prezzo = prezzo;
    }



    // getters
    public int getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }
    public String getDescrizione() {
        return descrizione;
    }
    public String getFoto() {
        return foto;
    }
    public double getPrezzo() {
        return prezzo;
    }
    public List<OffertaSpeciale> getOffertaSpeciale() {
        return offertaSpeciale;
    } 
    public List<Ingrediente> getIngredienti() {
        return ingredienti;
    }


    // setters
    public void setId(int id) {
        this.id = id;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }
    public void setFoto(String foto) {
        this.foto = foto;
    }
    public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }
    public void setOffertaSpeciale(List<OffertaSpeciale> offertaSpeciale) {
        this.offertaSpeciale = offertaSpeciale;
    }
    public void setIngredienti(List<Ingrediente> ingredienti) {
        this.ingredienti = ingredienti;
    }


    // metodo per formattare prezzo
    public String formattaPrezzo() {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.ITALY);
        DecimalFormat df = new DecimalFormat("#,##0.00€", symbols);
        return df.format(prezzo);
    }

    // override toString()
    @Override
    public String toString() {
        return "Pizza: nome = " + nome + " / descrizione = " + descrizione + " / foto = " + foto + " / prezzo = " + prezzo;
    }

    

}
