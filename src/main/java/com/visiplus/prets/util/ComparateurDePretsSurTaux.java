package com.visiplus.prets.util;

import com.visiplus.prets.business.Pret;
import java.util.Comparator;

public class ComparateurDePretsSurTaux implements Comparator<Pret> {
    @Override
    public int compare(Pret pret1, Pret pret2) {
        return Double.compare(pret2.getTauxAnnuel(), pret1.getTauxAnnuel());
    }
}
