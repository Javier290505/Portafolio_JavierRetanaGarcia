/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Portafolio_JavierRetanaGarcia.controller;

import java.security.Principal;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalController {

    @ModelAttribute("usuarioConectado")
    public String usuarioConectado(Principal principal) {

        return principal != null
                ? principal.getName()
                : null;
    }

    @ModelAttribute("esAdmin")
    public boolean esAdmin(Authentication authentication) {

        return tieneRol(authentication, "ROLE_ADMIN");
    }

    @ModelAttribute("esVendedor")
    public boolean esVendedor(Authentication authentication) {

        return tieneRol(authentication, "ROLE_VENDEDOR");
    }

    @ModelAttribute("esUsuario")
    public boolean esUsuario(Authentication authentication) {

        return tieneRol(authentication, "ROLE_USER");
    }

    private boolean tieneRol(Authentication authentication, String rol) {

        return authentication != null
                && authentication.isAuthenticated()
                && authentication.getAuthorities()
                        .stream()
                        .anyMatch(a -> a.getAuthority().equals(rol));
    }
}
