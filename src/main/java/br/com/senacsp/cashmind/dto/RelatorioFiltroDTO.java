package br.com.senacsp.cashmind.dto;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class RelatorioFiltroDTO {
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate periodoInicio;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate periodoFim;

    private Long categoriaId;
    private String tipo;
}
