package com.cinema.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Sala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nume;
    private int randuri;
    private int locuriPeRand;

    public Sala() {}

    public Sala(String nume, int randuri, int locuriPeRand) {
        this.nume = nume;
        this.randuri = randuri;
        this.locuriPeRand = locuriPeRand;
    }

    public Long getId() { return id; }
    public String getNume() { return nume; }
    public int getRanduri() { return randuri; }
    public int getLocuriPeRand() { return locuriPeRand; }
}
