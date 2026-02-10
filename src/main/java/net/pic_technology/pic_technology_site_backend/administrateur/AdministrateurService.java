package net.pic_technology.pic_technology_site_backend.administrateur;

import java.util.regex.Pattern;

import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import net.pic_technology.pic_technology_site_backend.dto.AdministrateurDTO;
import net.pic_technology.pic_technology_site_backend.dto.PwdDTO;
import net.pic_technology.pic_technology_site_backend.utils.ResponseHandler;

@Service
@RequiredArgsConstructor
public class AdministrateurService {
    @Autowired
    private  AdministrateurRepository administrateurRepository;
    private  PasswordEncoder passwordEncoder;

    public ResponseEntity<Object> getMe() {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Administrateur administrateur = administrateurRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("Administrateur introuvable"));
        AdministrateurDTO administrateurDTO = new AdministrateurDTO(administrateur.getNom(), administrateur.getPrenom(),
                administrateur.getEmail());
        return ResponseHandler.generateResponse("success", HttpStatus.OK, administrateurDTO);
    }

    public ResponseEntity<Object> updateMe(AdministrateurDTO admin) {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Administrateur administrateur = administrateurRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("Administrateur introuvable"));
        administrateur.setNom(admin.getNom());
        administrateur.setPrenom(admin.getPrenom());
        administrateur.setEmail(admin.getEmail());
        administrateurRepository.save(administrateur);
        return ResponseHandler.generateResponse("Votre profil à été modifié avec succès", HttpStatus.OK, admin);
    }

    public ResponseEntity<Object> changePwd(PwdDTO pwdDTO) throws BadRequestException {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Administrateur administrateur = administrateurRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("Administrateur introuvable"));
        if (!passwordEncoder.matches(pwdDTO.getOldPwd(), administrateur.getMotDePasse())) {
            throw new BadRequestException("L'ancien mot de passe est incorrect");
        }
        if (checkPwd(pwdDTO.getNewPwd()) != 5) {
            throw new BadRequestException("Le mot de passe doit contenir au moins une lettre majuscule, une lettre minuscule, un chiffre et un caractère spécial.");
        }
        administrateur.setMotDePasse(passwordEncoder.encode(pwdDTO.getNewPwd()));
        administrateurRepository.save(administrateur);
        return ResponseHandler.generateResponse("Votre mot de passe à été modifié avec succès", HttpStatus.OK, null);
    }

    private int checkPwd(String pwd) {
        int point = 0;
        Pattern[] arrayTest = {
                Pattern.compile("[0-9]"),
                Pattern.compile("[a-z]"),
                Pattern.compile("[A-Z]"),
                Pattern.compile("[^0-9a-zA-Z]")
        };
        for (Pattern item : arrayTest) {
            if (item.matcher(pwd).find()) {
                point += 1;
            }
        }
        if (point == 4 && pwd.length() >= 8) {
            point++;
        }
        return point;
    }

}
