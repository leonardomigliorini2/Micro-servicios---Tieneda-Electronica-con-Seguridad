package com.MicroserviciosSecurity.security.Service;




import com.MicroserviciosSecurity.security.Dto.AuthLoginRequestDto;
import com.MicroserviciosSecurity.security.Dto.AuthResponseDto;
import com.MicroserviciosSecurity.security.Entityes.UserSec;
import com.MicroserviciosSecurity.security.Repository.UserSecRepository;
import com.MicroserviciosSecurity.security.Utils.JwtUtils;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class UserDetailsServiceImp implements UserDetailsService {
    @Autowired
    private UserSecRepository userSecRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtils jwtUtils;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        UserSec userSec = userSecRepository.findUserEntityByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User " + username + " is not found"));
        List<GrantedAuthority> authorityList = new ArrayList<>();
        userSec.getRoleList()
                .forEach(role -> authorityList.add(new SimpleGrantedAuthority("ROLE_".concat(role.getRole()))));

        userSec.getRoleList().stream()
                .flatMap(role -> role.getPermissionsList().stream())
                .forEach(permission -> authorityList.add(new SimpleGrantedAuthority(permission.getPermissionName())));

        return new User(userSec.getUsername(),
                userSec.getPassword(),
                userSec.getEnabled(),
                userSec.getCredentialNotExpired(),
                userSec.getAccountNotLocked(),
                userSec.getAccountNotExpired(),
                authorityList);
    }

    public AuthResponseDto loginUser(@Valid AuthLoginRequestDto authLoginRequestDto) {
        String username = authLoginRequestDto.username();
        String password = authLoginRequestDto.password();
        Authentication authentication=this.authenticare( username,  password);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String accessToken= jwtUtils.createToken(authentication);
        AuthResponseDto authResponseDto=new AuthResponseDto(username,"login Succesfull",accessToken,true);
        return authResponseDto;

    }

    public Authentication authenticare(String username, String password) {
        UserDetails userDetails = this.loadUserByUsername(username);
        if (userDetails == null) {
            throw new BadCredentialsException("credentials are not true");

        }
        if (!passwordEncoder.matches(password, userDetails.getPassword())) {
            throw new BadCredentialsException("password is false");
        }
        return new UsernamePasswordAuthenticationToken(
                username, userDetails.getPassword(), userDetails.getAuthorities()
        );
    }
}
