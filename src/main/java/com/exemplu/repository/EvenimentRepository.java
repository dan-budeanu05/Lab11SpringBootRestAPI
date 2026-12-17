package com.exemplu.repository;

import com.exemplu.entity.Eveniment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface EvenimentRepository extends JpaRepository<Eveniment, Long> {

    //Cautam evenimentele dintr-o anumita locatie
    List<Eveniment> findByLocatie(String locatie);

    //Cautam evenimentele dintr-o anumita data
    List<Eveniment> findByData(LocalDate data);
}