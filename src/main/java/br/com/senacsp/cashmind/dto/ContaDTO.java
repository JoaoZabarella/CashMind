package br.com.senacsp.cashmind.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class ContaDTO {

    @NotBlank(message = "O nome da conta é obrigatório")
    private String nome;

    @NotNull(message = "O saldo inicial é obrigatório")
    private BigDecimal valor;
}
