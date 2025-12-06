package com.cinema.service;

import com.cinema.model.Film;
import com.cinema.model.Sala;
import com.cinema.model.Client;
import com.cinema.model.Bilet;
import com.cinema.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CinemaService {

    private final FilmRepository filmRepo;
    private final SalaRepository salaRepo;
    private final ClientRepository clientRepo;
    private final BiletRepository biletRepo;

    public CinemaService(FilmRepository filmRepo, SalaRepository salaRepo, ClientRepository clientRepo, BiletRepository biletRepo) {
        this.filmRepo = filmRepo;
        this.salaRepo = salaRepo;
        this.clientRepo = clientRepo;
        this.biletRepo = biletRepo;
    }

    public List<Film> getAllFilme() { return filmRepo.findAll(); }
    public List<Sala> getAllSali() { return salaRepo.findAll(); }
    public List<Client> getAllClienti() { return clientRepo.findAll(); }
    public List<Bilet> getAllBilete() { return biletRepo.findAll(); }

    public Film addFilm(Film film) { return filmRepo.save(film); }
    public Sala addSala(Sala sala) { return salaRepo.save(sala); }
    public Client addClient(Client client) { return clientRepo.save(client); }
    public Bilet addBilet(Bilet bilet) { return biletRepo.save(bilet); }
}
