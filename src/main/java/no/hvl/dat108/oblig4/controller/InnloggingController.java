package no.hvl.dat108.oblig4.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import no.hvl.dat108.oblig4.model.Deltager;
import no.hvl.dat108.oblig4.model.InnloggingModel;
import no.hvl.dat108.oblig4.repository.deltagerRepo;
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
public class InnloggingController {

    @Autowired
    InnloggingService innloggingService;

    @Autowired
    private PassordService passordService;

    @Autowired
    private deltagerRepo deltagerRepo;


    @GetMapping("/innloggingsskjema")
    public String visInnloggingsskjema() {
        return "innloggingsskjema";
    }

    @PostMapping("/innloggingsskjema")
    public String loggInn(
            @Valid @ModelAttribute InnloggingModel innloggingModel,
            BindingResult result,
            HttpServletRequest request,
            Model model){

        Deltager deltager = deltagerRepo.findByMobil(innloggingModel.getMobil());

        if(result.hasErrors()){
            model.addAttribute("feilmelding", "Ugyldig brukernavn og/eller passord");
            return "innloggingsskjema";
        }

        if(!passordService.erKorrektPassord(innloggingModel.getPassord(), deltager.getSalt(), deltager.getHash())){
            model.addAttribute("feilmelding", "Passordet er ikke riktig");
            return "innloggingsskjema";
        }

        innloggingService.loggInnBruker(request, deltager);


        return "redirect:/deltagerliste";
    }

    @PostMapping("/loggut")
    public String loggUt(HttpSession session, RedirectAttributes ra){

        innloggingService.loggUtBruker(session);

        ra.addFlashAttribute("feilmelding", "Du er nå logget ut");
        return "redirect:/innloggingsskjema";

    }

}
