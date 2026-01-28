package senai.pet.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import senai.pet.enums.porte;
import senai.pet.enums.tipo;

//criando tabela pet
@Entity
@Setter
@Getter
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



   public EntityPet(@NotBlank @NotEmpty String nome, int idade, @NotBlank porte porte, @NotBlank tipo tipo, String raca) {
      this.nome = nome;
      this.idade = idade;
      this.porte = porte;
      this.tipo = tipo;
      this.raca = raca;
   }
}


