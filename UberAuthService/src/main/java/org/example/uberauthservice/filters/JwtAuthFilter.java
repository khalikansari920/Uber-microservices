package org.example.uberauthservice.filters;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.uberauthservice.service.JwtService;
import org.example.uberauthservice.service.UserDetailsServiceImp;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    private JwtService jwtService;
    private UserDetailsServiceImp userDetailsServiceImp;


    public JwtAuthFilter(JwtService jwtService, UserDetailsServiceImp userDetailsServiceImp){
        this.jwtService=jwtService;
        this.userDetailsServiceImp=userDetailsServiceImp;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        //get the header of the incoming client request
        String receivedToken = null;
        if (request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                if(cookie.getName().equals("JwtToken")){
                    receivedToken = cookie.getValue();
                }
            }
        }

        System.out.println(receivedToken);

        if (receivedToken == null) {
            filterChain.doFilter(request,response);
            return;
        }

        //now extract the email (subject) from the token , we have a function in jwtService to do that
        String email = jwtService.extractEmail(receivedToken);

        if (email != null) {
            UserDetails userDetails = userDetailsServiceImp.loadUserByUsername(email);
            if (jwtService.validateToken(receivedToken, userDetails.getUsername())) {

                //creating a variable which has the userDetail from the db (already existing logged in user
                UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(userDetails, null,userDetails.getAuthorities());

                //telling it to save the incoming request in form of WebAuthenticationDetails class
                //webAuthenticationDetails is a local class which converts HttpServletRequest to local spring class of WebAuthenticationDetails
                usernamePasswordAuthenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                //storing it in the SecurityContextHolder so we can get the details whenever we want
                SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);

            }
        }
        filterChain.doFilter(request,response);
    }
}
