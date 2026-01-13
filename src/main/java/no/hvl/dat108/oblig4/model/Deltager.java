package no.hvl.dat108.oblig4.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(schema="dat108_oblig4")
public class Deltager {

    @NotBlank(message = "Fornavn må fylles ut")
    @Pattern(regexp = "^[A-ZÆØÅ][a-zæøåA-ZÆØÅ\\s-]{1,19}$",
            message = "Fornavn må starte med stor bokstav og være mellom 2 og 20 tegn")
    private String fornavn;

    @NotBlank(message = "Etternavn må fylles ut")
    @Pattern(regexp = "^[A-ZÆØÅ][a-zæøåA-ZÆØÅ-]{1,19}$",
            message = "Etternavn må starte med stor bokstav, være 2-20 tegn og ikke inneholde mellomrom")
    private String etternavn;

    @NotBlank(message = "Mobilnummer må fylles ut")
    @Pattern(regexp = "^[0-9]{8}$", message = "Mobilnummer må være 8 siffer")
    @Id
    private String mobil;


    private String salt;
    private String hash;

    @NotBlank(message = "Kjønn må velges")
    @Pattern(regexp = "^[MK]$", message = "Kjønn må være M eller K")
    private String kjonn;

public Deltager(){};

public Deltager(String fornavn, String etternavn, String mobil, String kjonn){
    this.fornavn = fornavn;
    this.etternavn = etternavn;
    this.mobil = mobil;
    this.kjonn = kjonn;
}
    public String getFornavn() {
        return fornavn;
    }

    public void setFornavn(String fornavn) {
        this.fornavn = fornavn;
    }

    public String getEtternavn() {
        return etternavn;
    }

    public void setEtternavn(String etternavn) {
        this.etternavn = etternavn;
    }

    public String getMobil() {
        return mobil;
    }

    public void setMobil(String mobil) {
        this.mobil = mobil;
    }

    public String getKjonn() {
        return kjonn;
    }

    public String getSalt() {
        return salt;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }

    public String getHash() {
        return hash;
    }

    public void setHash(String hash) {
        this.hash = hash;
    }

    public void setKjonn(String kjonn) {
        this.kjonn = kjonn;
    }
}
