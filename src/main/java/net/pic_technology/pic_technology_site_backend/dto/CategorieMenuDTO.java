package net.pic_technology.pic_technology_site_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class CategorieMenuDTO {
    private int id;
    private String titre;
    private List<ServiceMenuDTO> services;
}

