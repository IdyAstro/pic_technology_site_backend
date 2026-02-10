package net.pic_technology.pic_technology_site_backend.configuration.contact;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import net.pic_technology.pic_technology_site_backend.dto.ContactMsgDTO;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1")
public class ContactController {
    
    private final ContactService contactService;

    @GetMapping("/public/config/contact/get")
    public ResponseEntity<Object> getContact() {
        return contactService.getContact();
    }

    @PostMapping("/public/contact/send")
    public ResponseEntity<Object> sendContactMsg(@Valid @RequestBody ContactMsgDTO contactMsgDTO) {
        return contactService.sendContactEmail(contactMsgDTO);
    }

    @PutMapping("/config/contact/update")
    public ResponseEntity<Object> updateContact(@Valid @RequestBody Contact contact) {
        return contactService.updateContact(contact);
    }
}
