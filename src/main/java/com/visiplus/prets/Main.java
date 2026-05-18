package com.visiplus.prets;

import com.visiplus.prets.business.Client;
import com.visiplus.prets.business.Pret;
import com.visiplus.prets.util.ComparateurDePretsSurTaux;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Client> clients = new ArrayList<>();
    private static List<Pret> prets = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        ajouterClient();
        int choix = 0;
        while (choix != 5) {
            afficherMenuPrincipal();
            choix = demanderChoix();

            if (choix == 1) {
                afficherPretParMontant();
            } else if (choix == 2) {
                afficherPretsparTaux();
            } else if (choix == 3) {
                sc.nextLine();
                System.out.println("Veuillez renseigner vos 2 dates (exemple : 1/05/2026, 31/12/2026) : ");
                String[] parts = sc.nextLine().split(",");

                DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate d1 = LocalDate.parse(parts[0].trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                LocalDate d2 = LocalDate.parse(parts[1].trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));

                afficherPretsParDate(d1, d2);
            } else if (choix == 4) {
                ajouterPret();
            }
        }
    }

    private static void afficherMenuPrincipal() {
        System.out.println("""
                1. Voir tous les prêts triées par montant (du plus élevé au plus petit)
                2. Voir tous les prêts triées par taux (du plus élevé au plus petit)
                3. Voir la liste des prêts qui débutent entre deux dates données
                4. Ajouter un prêt
                5. Quitter
                """);
    }

    //Méthode non expliquée, je ne vois pas quoi mettre en arguments.
    //private static int  demanderChoix(String string1, int int1, int int2) {
    private static int  demanderChoix() {
        System.out.println("Faites votre choix : ");
        return sc.nextInt();
    }

    private static void afficherClients() {
        for (Client c : clients) {
            System.out.println(c.getId() + ". " + c.getNom() + " " + c.getPrenom());
        }
    }

    private static void afficherPretParMontant() {
        prets.stream()
                .sorted(Comparator.comparing(Pret::getMontantDemande).reversed())
                .forEach(System.out::println);
    }

    private static void afficherPretsparTaux(){
        prets.stream()
                .sorted(new ComparateurDePretsSurTaux())
                .forEach(System.out::println);
    }

    private static void afficherPretsParDate(LocalDate d1, LocalDate d2) {
        prets.stream()
                .filter(p -> !p.getDateEffet().isBefore(d1) && !p.getDateEffet().isAfter(d2))
                .forEach(System.out::println);
    }

    private static void ajouterClient() {
        for (int i=0; i<5; i++){
            clients.add(new Client((long) i, "NOM" + i, "Prenom" + i));
        }
    }

    private static void ajouterPret() {
        afficherClients();

        System.out.println("Veuillez saisir l'id du client concerné : ");
        int id = sc.nextInt();
        System.out.println("Veuillez saisir le montant demandé : ");
        double montant = sc.nextLong();
        System.out.println("Veuillez saisir le taux annuel : ");
        int taux = sc.nextInt();

        //Je ne vois pas où renseigner la durée dans un Pret
        System.out.println("Veuillez saisir lla durée en mois : ");
        int duree = sc.nextInt();

        sc.nextLine();
        System.out.println("Veuillez saisir la date d'effet au format MM/yyyy : ");
        String date = sc.nextLine();

        LocalDate d = LocalDate.parse("01/" + date, DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        ajouterPret(prets.size(), montant, clients.get(id),taux, d);

        System.out.println(
                "Voici les détails du prêt : id : Pret " + prets.size() +
                        ", client : " + clients.get(id).getPrenom() +
                        " " + clients.get(id).getNom() +
                        ", montant emprunté : " + montant +
                        ", mensualité : " + taux
        );

        //Je ne vois pas comment afficher un tableau dont je n'ai ni les données, ni la logique métier.
    }

    private static void ajouterPret(int id, double montant, Client client, double tauxAnnuel, LocalDate date) {
        Pret pret = new Pret((long) id, date, client, tauxAnnuel, montant);

        prets.add(pret);
    }
}

