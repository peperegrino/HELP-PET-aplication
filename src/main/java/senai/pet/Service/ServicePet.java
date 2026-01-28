package senai.pet.Service;


import org.springframework.stereotype.Service;
import senai.pet.DTO.DtoPet;
import senai.pet.Entity.EntityPet;
import senai.pet.repository.Repository;

@Service
public class ServicePet {
    private Repository repository;

    public ServicePet(Repository repository) {this.repository = repository;}

    public String salvar(DtoPet dto) {
        EntityPet pet = new EntityPet(dto.getNome(), dto.getIdade(),dto.getPorte(), dto.getTipo(), dto.getRaca());

        repository.save(pet);
        return "Salvo com sucesso";

    }

}
