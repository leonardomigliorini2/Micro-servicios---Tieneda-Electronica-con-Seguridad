package com.MicroserviciosSecurity.security.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@PreAuthorize("denyAll()")
public class TestController {

    @GetMapping("/withSec") @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public String withSecurity(){
        return "with security";
    }

    @GetMapping("/withOuthSec") @PreAuthorize("permitAll()")
    public String whitOutSec(){
        return "whith Out Security";
    }

}
