package senai.pet.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import senai.pet.enums.porte;
import senai.pet.enums.tipo;
@Setter
@Getter
@NoArgsConstructor

public class DtoPet {
 @NotBlank
 @NotEmpty
    private String nome;
    private int idade;
    @NotBlank
 private porte porte;
    @NotBlank
    private tipo tipo;
    private String raca;

    public DtoPet(String nome, int idade, porte porte, tipo tipo, String raca) {
        this.nome = nome;
        this.idade = idade;
        this.porte = porte;
        this.tipo = tipo;
        this.raca = raca;
    }
}
