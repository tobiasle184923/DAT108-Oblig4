package no.hvl.dat108.oblig4.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class InnloggingModel {


    @Pattern(regexp = "^[0-9]{8}$", message = "Mobilnummer må være 8 siffer")
    private String mobil;

    @Pattern(regexp = "^.{8,}$", message = "Passord må ha minst 8 tegn")
    private String passord;

    public InnloggingModel() {}

    public InnloggingModel(String mobil, String passord) {
        this.mobil = mobil;
        this.passord = passord;
    }

    public String getMobil() {
        return mobil;
    }

    public void setMobil(String mobil) {
        this.mobil = mobil;
    }

    public String getPassord() {
        return passord;
    }

    public void setPassord(String passord) {
        this.passord = passord;
    }
}

