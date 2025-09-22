package org.lessons.spring_la_mia_pizzeria_crud.model;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "pizze") 
public class Pizza {

    // attributi
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @NotNull
    @NotBlank(message = "Il nome della pizza è obbligatorio")
    @Size(max=20, message="Il nome della pizza è troppo lungo")
    private String nome;

    @NotNull
    @NotBlank(message = "La descrizione della pizza è obbligatoria")
    private String descrizione;

    private String foto;

    @NotNull(message = "Il prezzo della pizza è obbligatorio")
    @Min(value=0)
    private double prezzo;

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


    public String formattaPrezzo() {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.ITALY);
        DecimalFormat df = new DecimalFormat("#,##0.00€", symbols);
        return df.format(prezzo);
    }


    @Override
    public String toString() {
        return "Pizza: nome = " + nome + " / descrizione = " + descrizione + " / foto = " + foto + " / prezzo = " + prezzo;
    } 

}
