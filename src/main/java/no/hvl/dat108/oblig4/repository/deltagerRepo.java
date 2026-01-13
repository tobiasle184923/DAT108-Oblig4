package no.hvl.dat108.oblig4.repository;

import no.hvl.dat108.oblig4.model.Deltager;
import org.springframework.data.jpa.repository.JpaRepository;

public interface deltagerRepo extends JpaRepository<Deltager, String> {
    Deltager findByMobil(String mobil);
    boolean existsByMobil(String mobil);
}
