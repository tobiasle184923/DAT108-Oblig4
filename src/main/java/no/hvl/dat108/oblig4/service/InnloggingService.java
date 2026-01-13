package no.hvl.dat108.oblig4.service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import no.hvl.dat108.oblig4.model.Deltager;
import org.springframework.stereotype.Service;

@Service
public class InnloggingService {

    public void loggUtBruker(HttpSession session){
        if (session != null){
            session.invalidate();
        }
    }

    public void loggInnBruker(HttpServletRequest request, Deltager deltager){

       HttpSession existingSession = request.getSession(false);
       loggUtBruker(existingSession);

        HttpSession session = request.getSession(true);
        session.setAttribute("deltager", deltager);
        session.setMaxInactiveInterval(60);

    }

    public boolean erBrukerInnlogget(HttpSession session){
        return session != null && session.getAttribute("deltager") != null;
    }
}
