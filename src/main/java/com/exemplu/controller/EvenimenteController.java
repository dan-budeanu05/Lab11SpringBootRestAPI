package com.exemplu.controller;

import com.exemplu.entity.Eveniment;
import com.exemplu.repository.EvenimentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/jpa/evenimente")
public class EvenimenteController {

    @Autowired
    private EvenimentRepository repository;

    // 1. Afisarea tuturor evenimentelor
    @GetMapping
    public List<Eveniment> findAll() {
        return repository.findAll();
    }

    // 2. Afisarea evenimentelor dintr-o anumita locatie
    @GetMapping("/locatie/{locatie}")
    public List<Eveniment> findByLocatie(@PathVariable String locatie) {
        return repository.findByLocatie(locatie);
    }

    // 3. Afisarea evenimentelor dintr-o anumita data
    @GetMapping("/data/{data}")
    public List<Eveniment> findByData(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {
        return repository.findByData(data);
    }

    // 4. Adaugarea unui eveniment
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Eveniment saveEveniment(@RequestBody Eveniment eveniment) {

        eveniment.setId(0);
        return repository.save(eveniment);
    }

    // 5. Actualizarea unui eveniment
    @PutMapping
    public Eveniment updateEveniment(@RequestBody Eveniment eveniment) {

        Optional<Eveniment> optionalEveniment = repository.findById(eveniment.getId());

        if (optionalEveniment.isEmpty()) {
            throw new EvenimentNotFoundException("Evenimentul cu id-ul " + eveniment.getId() + " nu a fost gasit!");
        }

        Eveniment evenimentGasit = optionalEveniment.get();

        evenimentGasit.setDenumire(eveniment.getDenumire());
        evenimentGasit.setLocatie(eveniment.getLocatie());
        evenimentGasit.setData(eveniment.getData());
        evenimentGasit.setTimpul(eveniment.getTimpul());
        evenimentGasit.setPretBilet(eveniment.getPretBilet());

        return repository.save(evenimentGasit);
    }

    // 6. Stergerea unui eveniment dupa id
    @DeleteMapping("/id/{id}")
    public String deleteById(@PathVariable long id) {
        if (!repository.existsById(id)) {
            return "Evenimentul cu id-ul " + id + " nu exista!";
        }

        repository.deleteById(id);
        return "Evenimentul cu id-ul " + id + " a fost sters cu succes!";
    }

}