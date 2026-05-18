package com.visiplus.prets.business;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Pret implements Comparable {

    Long id;
    double montantMensualite;
    LocalDate dateEffet;
    Long compteur;
    Client client;
    double tauxAnnuel;
    LocalDateTime dateHeureSouscription;
    List<Mensualite> mensualites;
    double montantDemande;

    public Pret(Long id, LocalDate dateEffet, Client client, double tauxAnnuel, double montantDemande) {
        this.id = id;
        this.dateEffet = dateEffet;
        this.client = client;
        this.tauxAnnuel = tauxAnnuel;
        this.montantDemande = montantDemande;
    }

    @Override
    public int compareTo(Object o) {
        return 0;
    }

    public LocalDate getDateEffet() {
        return dateEffet;
    }

    public Long getId() {
        return id;
    }

    public double getMontantDemande() {
        return montantDemande;
    }

    public double getTauxAnnuel() {
        return tauxAnnuel;
    }

    @Override
    public String toString() {
        return "Pret{" +
                "id=" + id +
                ", montantMensualite=" + montantMensualite +
                ", dateEffet=" + dateEffet +
                ", compteur=" + compteur +
                ", client=" + client +
                ", tauxAnnuel=" + tauxAnnuel +
                ", dateHeureSouscription=" + dateHeureSouscription +
                ", mensualites=" + mensualites +
                ", montantDemande=" + montantDemande +
                '}';
    }
}
