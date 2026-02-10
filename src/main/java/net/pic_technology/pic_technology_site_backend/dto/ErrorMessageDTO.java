package net.pic_technology.pic_technology_site_backend.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorMessageDTO {
    private int status;
    private Date timestemp;
    private String message;
}
