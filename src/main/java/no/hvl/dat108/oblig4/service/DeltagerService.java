package no.hvl.dat108.oblig4.service;

import no.hvl.dat108.oblig4.model.Deltager;
import no.hvl.dat108.oblig4.repository.deltagerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static java.lang.String.CASE_INSENSITIVE_ORDER;

@Service
public class DeltagerService {

    @Autowired
    deltagerRepo deltagerRepo;

    public boolean leggTilDeltager(Deltager deltager) {
        if(deltager == null || deltager.getMobil() == null) return false;
        if(erPåmeldt(deltager.getMobil())) return false;
        deltagerRepo.save(deltager);
        return true;
    }

    public List<Deltager> hentAlleSortert(){
        return deltagerRepo.findAll().stream()
                .sorted(Comparator.comparing(Deltager :: getFornavn, CASE_INSENSITIVE_ORDER)
                        .thenComparing(Deltager::getEtternavn, CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }

    public boolean erPåmeldt(String mobil){
        if(mobil == null) return false;
        return deltagerRepo.existsByMobil(mobil);

    }

}
