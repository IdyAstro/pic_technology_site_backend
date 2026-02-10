package net.pic_technology.pic_technology_site_backend.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import net.pic_technology.pic_technology_site_backend.administrateur.Administrateur;
import net.pic_technology.pic_technology_site_backend.administrateur.AdministrateurRepository;

@Component
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final AdministrateurRepository adminsRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Administrateur administrateur;
        if (adminsRepository.findByEmail(email).isPresent())
            administrateur = adminsRepository.findByEmail(email).get();
        else
            throw new UsernameNotFoundException("Adresse ou mot de passe incorrect");

        return new CustomUserDetails(administrateur);
    }
}
