package com.cinema.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Film {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titlu;
    private String gen;
    private int durata;         // minute
    private int popularitate;   // 1-10

    public Film() {}

    public Film(String titlu, String gen, int durata, int popularitate) {
        this.titlu = titlu;
        this.gen = gen;
        this.durata = durata;
        this.popularitate = popularitate;
    }

    public Long getId() { return id; }
    public String getTitlu() { return titlu; }
    public String getGen() { return gen; }
    public int getDurata() { return durata; }
    public int getPopularitate() { return popularitate; }

    public void setTitlu(String titlu) { this.titlu = titlu; }
    public void setGen(String gen) { this.gen = gen; }
    public void setDurata(int durata) { this.durata = durata; }
    public void setPopularitate(int popularitate) { this.popularitate = popularitate; }
}
