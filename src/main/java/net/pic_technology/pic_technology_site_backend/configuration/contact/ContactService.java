package net.pic_technology.pic_technology_site_backend.configuration.contact;

import java.io.UnsupportedEncodingException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import net.pic_technology.pic_technology_site_backend.dto.ContactMsgDTO;
import net.pic_technology.pic_technology_site_backend.utils.ResponseHandler;

@Service
@RequiredArgsConstructor
public class ContactService {
    
    private final ContactRepository contactRepository;
    private final JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    public String sender;
    @Value("${mail.send.to}")
    public String sendTo;

    public ResponseEntity<Object> getContact(){
        return ResponseHandler.generateResponse("success", HttpStatus.OK, contactRepository.findById(1).get());
    }

    public ResponseEntity<Object> sendContactEmail(ContactMsgDTO contactMsgDTO) {
        try {
            boolean mailSent = sendMail(contactMsgDTO);
            if (!mailSent) {
                // Retourner 500 avec un message clair si le mail n'a pas pu être envoyé
                return ResponseHandler.generateResponse(
                        "Erreur lors de l'envoi du mail. Vérifiez la configuration SMTP.",
                        HttpStatus.INTERNAL_SERVER_ERROR,
                        null
                );
            }
            // Succès
            return ResponseHandler.generateResponse(
                    "Votre message a été envoyé avec succès !",
                    HttpStatus.OK,
                    null
            );
        } catch (Exception e) {
            // Log l'erreur côté serveur
            e.printStackTrace();
            return ResponseHandler.generateResponse(
                    "Une erreur inattendue est survenue : " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    null
            );
        }
    }



    public ResponseEntity<Object> updateContact(Contact contact) {
        if (contactRepository.findById(contact.getId()).isEmpty()) {
            throw new EntityNotFoundException("Contact introuvable");
        }
        return ResponseHandler.generateResponse("Les informations des contacts du site on été modifiés avec succès", HttpStatus.OK, contactRepository.save(contact));
    }

    private boolean sendMail(ContactMsgDTO contactMsgDTO) {
        try {
            MimeMessage mimeMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, false, "UTF-8");

            if (sender == null || sendTo == null) {
                throw new RuntimeException("Adresse expéditeur ou destinataire non configurée");
            }

            String msg = String.format(
                    "Prénom: %s%nNom: %s%nEmail: %s%nTéléphone: %s%nMessage:%n%s",
                    contactMsgDTO.getPrenom(),
                    contactMsgDTO.getNom(),
                    contactMsgDTO.getEmail(),
                    contactMsgDTO.getTelephone(),
                    contactMsgDTO.getMessage()
            );

            helper.setFrom(sender, "Contact site web");
            helper.setTo(sendTo);
            helper.setSubject(contactMsgDTO.getSujet());
            helper.setText(msg, false); // false = texte simple

            javaMailSender.send(mimeMessage);
            return true;

        } catch (MessagingException | UnsupportedEncodingException e) {
            e.printStackTrace(); // Affiche l’erreur complète dans la console
            return false;
        }
    }

}
