package com.MicroserviciosSecurity.security.ConfigSecurity.Filter;

import com.MicroserviciosSecurity.security.Utils.JwtUtils;
import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.hibernate.sql.ast.tree.expression.Collation;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.http.HttpHeaders;
import java.io.IOException;
import java.util.Collection;


public class JwtValidator extends OncePerRequestFilter {
   public JwtUtils jwtUtils;
   public JwtValidator(JwtUtils jwtUtils){
       this.jwtUtils=jwtUtils;
   }

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain) throws ServletException, IOException {
        String path = request.getServletPath();
        if (path.startsWith("/auth")) {
            filterChain.doFilter(request, response);
            return;}
            String jwToken=request.getHeader(HttpHeaders.AUTHORIZATION);
       if (jwToken!=null){
           jwToken=jwToken.substring(7);
           DecodedJWT decodedJWT= jwtUtils.validateToken(jwToken);
           String userName= jwtUtils.extractUsername(decodedJWT);
           String authorities=jwtUtils.getSpecificClaim(decodedJWT,"authorities").asString();
           Collection<? extends GrantedAuthority> authoritiesList= AuthorityUtils.commaSeparatedStringToAuthorityList(authorities);
           SecurityContext context= SecurityContextHolder.getContext();
           Authentication authentication=new UsernamePasswordAuthenticationToken(userName,null,authoritiesList);
           context.setAuthentication(authentication);
           SecurityContextHolder.setContext(context);
       }
       filterChain.doFilter(request,response);

    }
}
