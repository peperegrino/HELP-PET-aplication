package senai.pet.Controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import senai.pet.DTO.DtoPet;
import senai.pet.Service.ServicePet;

@RestController
@RequestMapping("EntityPet")

public class PetController {
    private ServicePet servicePet;

    private PetController(ServicePet servicePet) {
        this.servicePet = servicePet;
    }

    @PostMapping
    public ResponseEntity<?> savePet(@Valid @RequestBody DtoPet dto) {
        return ResponseEntity.ok("salvo");
    }

}