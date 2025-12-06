package com.cinema.model;

import jakarta.persistence.*;

@Entity
public class Bilet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Client client;

    @ManyToOne
    private Film film;

    private int rand;
    private int loc;

    public Bilet() {}

    public Bilet(Client client, Film film, int rand, int loc) {
        this.client = client;
        this.film = film;
        this.rand = rand;
        this.loc = loc;
    }

    public Long getId() { return id; }
    public Client getClient() { return client; }
    public Film getFilm() { return film; }
    public int getRand() { return rand; }
    public int getLoc() { return loc; }

    public void setClient(Client client) { this.client = client; }
    public void setFilm(Film film) { this.film = film; }
    public void setRand(int rand) { this.rand = rand; }
    public void setLoc(int loc) { this.loc = loc; }
}
