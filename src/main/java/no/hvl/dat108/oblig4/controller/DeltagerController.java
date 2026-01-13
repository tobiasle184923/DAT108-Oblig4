package no.hvl.dat108.oblig4.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import no.hvl.dat108.oblig4.model.Deltager;
import no.hvl.dat108.oblig4.repository.deltagerRepo;
import no.hvl.dat108.oblig4.service.DeltagerService;
import no.hvl.dat108.oblig4.service.InnloggingService;
import no.hvl.dat108.oblig4.service.PassordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class DeltagerController {

    @Autowired
    private DeltagerService deltagerService;

    @Autowired
    private deltagerRepo deltagerRepo;

    @Autowired
    private PassordService passordService;
    @Autowired
    private InnloggingService innloggingService;

    @GetMapping("/")
    public String root() {
        return "redirect:/paameldingsskjema";
    }

    @GetMapping("/paameldingsskjema")
    public String visPaameldingskjema(Model model) {
        model.addAttribute("deltager", new Deltager());
        return "paameldingsskjema";
    }

    @PostMapping("/paameldingsskjema")
    public String registrerDeltager(
            @Valid @ModelAttribute Deltager deltager,
            BindingResult result,
            String passord,
            String passordRep,
            RedirectAttributes redirectAttributes,
            Model model,
            HttpServletRequest request) {

        if (result.hasErrors()){
            model.addAttribute("feilmelding", "Påmeldingsdetaljer er ugyldige");
            return "paameldingsskjema";
        }

        if(deltagerService.erPåmeldt(deltager.getMobil())){
            model.addAttribute("feilmelding", "Mobilnummer er allerede registrert");
            return "paameldingsskjema";
        }

        String regex = "^(?=.{8,}$)(?=(.*\\d){2,})(?=.*[A-Z]).*$";
        if(passord == null || !passord.matches(regex)){
            model.addAttribute("feilmelding", "Passordet må ha minst 8 tegn med minst to tall og én stor bokstav");
            return "paameldingsskjema";
        }

        if(passord == null || !passord.equals(passordRep)){
            model.addAttribute("feilmelding", "Passordene stemmer ikke");
            return "paameldingsskjema";
        }

    String salt = passordService.genererTilfeldigSalt();
    String hash = passordService.hashMedSalt(passord,salt);

        deltager.setSalt(salt);
        deltager.setHash(hash);

        deltagerService.leggTilDeltager(deltager);

        innloggingService.loggInnBruker(request, deltager);

        redirectAttributes.addFlashAttribute("deltager", deltager);
        return "redirect:/paameldt";

    }

    @GetMapping("/deltagerliste")
    public String visDeltagerliste(HttpSession session, RedirectAttributes ra, Model model) {

        if(!innloggingService.erBrukerInnlogget(session)){
            ra.addFlashAttribute("redirectMessage", "Du må være innlogget for å se deltagerlisten");
            return "redirect:/innloggingsskjema";
        }

        model.addAttribute("deltagere", deltagerService.hentAlleSortert());
        return "deltagerliste";
    }

    @GetMapping("/paameldt")
    public String visPaameldt() {
        return "paameldt";
    }



}
