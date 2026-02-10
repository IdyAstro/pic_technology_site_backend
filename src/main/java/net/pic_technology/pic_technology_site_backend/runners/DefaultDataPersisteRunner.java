package net.pic_technology.pic_technology_site_backend.runners;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import net.pic_technology.pic_technology_site_backend.administrateur.Administrateur;
import net.pic_technology.pic_technology_site_backend.administrateur.AdministrateurRepository;
import net.pic_technology.pic_technology_site_backend.configuration.contact.Contact;
import net.pic_technology.pic_technology_site_backend.configuration.contact.ContactRepository;

@Component
@RequiredArgsConstructor
public class DefaultDataPersisteRunner implements CommandLineRunner {

    private final AdministrateurRepository administrateurRepository;
    private final ContactRepository contactRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        intDefaultAdmin();
        intDefaultContact();
    }

    private void intDefaultAdmin() {
        if (administrateurRepository.count() == 0) {
            Administrateur administrateur = new Administrateur();
            administrateur.setPrenom("Adama");
            administrateur.setNom("Konaké");
            administrateur.setEmail("adamakonake@pic-technology.net");
            administrateur.setMotDePasse(passwordEncoder.encode("UserID@2025"));
            administrateurRepository.save(administrateur);
        }
    }

    private void intDefaultContact() {
        if (contactRepository.count() == 0) {
            Contact contact = new Contact();
            contact.setAdresse("ACI 2000 Rue: 332 / Porte: 008");
            contact.setEmail("espace@pic-technologie.net");
            contact.setTelephone("(+223) 20 23 01 66 / (+223) 66 86 98 05");
            contact.setPropos("""
                    La Société <span class="text-primary fw-bold">PIC
                                TECHNOLOGY</span> est une société de prestations de services
                            informatique et télécommunication située à Hamdallaye ACI 2000 Bamako-Mali. PIC TECHNOLOGY
                            est présente auprès de ses clients en amont, par le Conseil Informatique, l’Analyse des
                            besoins, l’évaluation des coûts et des risques de faisabilité, en cours de projet, pour que
                            les solutions soient toujours justes, conformes et adaptées aux attentes, en aval par le
                            suivi, la maintenance, l’évolution des produits et solutions informatiques.</p>
            """);
            contactRepository.save(contact);
        }
    }

}
