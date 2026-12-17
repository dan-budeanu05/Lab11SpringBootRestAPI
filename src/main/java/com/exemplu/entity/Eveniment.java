package com.exemplu.entity;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "evenimente")

public class Eveniment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String denumire;

    private String locatie;

    @Column(name = "data_eveniment")
    private LocalDate data;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "HH:mm")
    private LocalTime timpul;

    @Column(name = "pret_bilet")
    private float pretBilet;




//    public Eveniment() {
//    }
//
//    public Eveniment(String denumire, String locatie, LocalDate data, LocalTime timpul, float pretBilet) {
//        this.denumire = denumire;
//        this.locatie = locatie;
//        this.data = data;
//        this.timpul = timpul;
//        this.pretBilet = pretBilet;
//    }

//    public long getId() {
//        return id;
//    }
//
//    public void setId(long id) {
//        this.id = id;
//    }
//
//    public String getDenumire() {
//        return denumire;
//    }
//
//    public void setDenumire(String denumire) {
//        this.denumire = denumire;
//    }
//
//    public String getLocatie() {
//        return locatie;
//    }
//
//    public void setLocatie(String locatie) {
//        this.locatie = locatie;
//    }
//
//    public LocalDate getData() {
//        return data;
//    }
//
//    public void setData(LocalDate data) {
//        this.data = data;
//    }
//
//    public LocalTime getTimpul() {
//        return timpul;
//    }
//
//    public void setTimpul(LocalTime timpul) {
//        this.timpul = timpul;
//    }
//
//    public float getPretBilet() {
//        return pretBilet;
//    }
//
//    public void setPretBilet(float pretBilet) {
//        this.pretBilet = pretBilet;
//    }

//    @Override
//    public String toString() {
//        return "Eveniment{" +
//                "id=" + getId() +
//                ", denumire='" + getDenumire() + '\'' +
//                ", locatie='" + getLocatie() + '\'' +
//                ", data=" + getData() +
//                ", timpul=" + getTimpul() +
//                ", pretBilet=" + getPretBilet() +
//                '}';
//    }
}