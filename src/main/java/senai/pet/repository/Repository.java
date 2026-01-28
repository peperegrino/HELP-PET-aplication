package senai.pet.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import senai.pet.Entity.EntityPet;

@org.springframework.stereotype.Repository
public interface Repository extends JpaRepository<EntityPet,Long> {


}
