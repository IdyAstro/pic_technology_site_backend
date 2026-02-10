package net.pic_technology.pic_technology_site_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class PwdDTO {
    
    @NotBlank(message = "L'ancien mot de passe ne doit pas être vide")
    private String oldPwd;
    @NotBlank(message = "Le nouveau mot de passe ne doit pas être vide")
    private String newPwd;

}
