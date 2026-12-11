package ch.zhaw.untitled_feature.security;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * Im Demo-Profil wird automatisch als Noemi (ID 1) eingeloggt,
 * damit Recruiter alle Features ohne Login sehen können.
 */
@Component
@Profile("demo")
@Order(1)
public class DemoAutoLoginFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpReq = (HttpServletRequest) request;
        HttpSession session = httpReq.getSession(true);

        if (session.getAttribute("loggedInArtistId") == null) {
            session.setAttribute("loggedInArtistId", 1L);
            session.setAttribute("loggedInArtistIsAdmin", false);
        }

        chain.doFilter(request, response);
    }
}
