// Valideringsfunksjoner for påmeldingsskjema

function validerFornavn() {
    const fornavn = document.getElementById('fornavn');
    const verdi = fornavn.value.trim();

    if (verdi.length < 2 || verdi.length > 20) {
        fornavn.setCustomValidity('Fornavn må være mellom 2 og 20 tegn');
        return false;
    }

    if (!/^[A-ZÆØÅ]/.test(verdi)) {
        fornavn.setCustomValidity('Fornavn må starte med stor bokstav');
        return false;
    }

    if (!/^[A-ZÆØÅa-zæøå\s-]+$/.test(verdi)) {
        fornavn.setCustomValidity('Fornavn kan bare inneholde bokstaver, mellomrom og bindestrek');
        return false;
    }

    fornavn.setCustomValidity('');
    return true;
}

function validerEtternavn() {
    const etternavn = document.getElementById('etternavn');
    const verdi = etternavn.value.trim();

    if (verdi.length < 2 || verdi.length > 20) {
        etternavn.setCustomValidity('Etternavn må være mellom 2 og 20 tegn');
        return false;
    }

    if (!/^[A-ZÆØÅ]/.test(verdi)) {
        etternavn.setCustomValidity('Etternavn må starte med stor bokstav');
        return false;
    }

    if (!/^[A-ZÆØÅa-zæøå-]+$/.test(verdi)) {
        etternavn.setCustomValidity('Etternavn kan bare inneholde bokstaver og bindestrek (ikke mellomrom)');
        return false;
    }

    etternavn.setCustomValidity('');
    return true;
}

function validerMobil() {
    const mobil = document.getElementById('mobil');
    const verdi = mobil.value.trim();

    if (!/^[0-9]{8}$/.test(verdi)) {
        mobil.setCustomValidity('Mobilnummer må være nøyaktig 8 siffer');
        return false;
    }

    mobil.setCustomValidity('');
    return true;
}

function validerPassord() {
    const passord = document.getElementById('passord');
    const verdi = passord.value;

    if (verdi.length < 8) {
        passord.setCustomValidity('Passord må være minst 8 tegn');
        return false;
    }

    if (!/[A-ZÆØÅ]/.test(verdi)) {
        passord.setCustomValidity('Passord må inneholde minst én stor bokstav');
        return false;
    }

    const antallTall = (verdi.match(/\d/g) || []).length;
    if (antallTall < 2) {
        passord.setCustomValidity('Passord må inneholde minst to tall');
        return false;
    }

    passord.setCustomValidity('');
    return true;
}

function validerPassordMatch() {
    const passord = document.getElementById('passord');
    const passordRep = document.getElementById('passordRep');

    if (passord.value !== passordRep.value) {
        passordRep.setCustomValidity('Passordene må være like');
        return false;
    }

    passordRep.setCustomValidity('');
    return true;
}

function validerKjonn() {
    const mann = document.querySelector('input[name="kjonn"][value="M"]');
    const kvinne = document.querySelector('input[name="kjonn"][value="K"]');

    if (!mann.checked && !kvinne.checked) {
        alert('Du må velge kjønn');
        return false;
    }

    return true;
}

// Legg til event listeners når siden lastes
document.addEventListener('DOMContentLoaded', function() {
    const form = document.querySelector('form');

    // Valider felt når bruker skriver
    document.getElementById('fornavn').addEventListener('input', validerFornavn);
    document.getElementById('etternavn').addEventListener('input', validerEtternavn);
    document.getElementById('mobil').addEventListener('input', validerMobil);
    document.getElementById('passord').addEventListener('input', function() {
        validerPassord();
        validerPassordMatch(); // Sjekk også match hvis repetert er fylt ut
    });
    document.getElementById('passordRep').addEventListener('input', validerPassordMatch);

    // Valider alt ved innsending
    form.addEventListener('submit', function(e) {
        let gyldig = true;

        gyldig = validerFornavn() && gyldig;
        gyldig = validerEtternavn() && gyldig;
        gyldig = validerMobil() && gyldig;
        gyldig = validerPassord() && gyldig;
        gyldig = validerPassordMatch() && gyldig;
        gyldig = validerKjonn() && gyldig;

        if (!gyldig) {
            e.preventDefault();
        }
    });
});