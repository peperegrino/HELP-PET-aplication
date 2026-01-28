package senai.pet.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import senai.pet.enums.porte;
import senai.pet.enums.tipo;

//criando tabela pet
@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name =  "animais")

public class EntityPet {
   @Id
   @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
   private String nome;
   private int idade;
   private porte porte;
   private tipo tipo;
   private String raca;


}


