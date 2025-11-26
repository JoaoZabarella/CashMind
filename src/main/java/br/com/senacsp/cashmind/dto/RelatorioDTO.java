package br.com.senacsp.cashmind.dto;

import br.com.senacsp.cashmind.entity.Transacao;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
@Builder
public class RelatorioDTO {
    private List<Transacao> transacoes;
    private BigDecimal totalReceitas;
    private BigDecimal totalDespesas;
    private Map<String, BigDecimal> distribuicaoPorCategoria;
    private Map<String, Map<String, BigDecimal>> evolucaoMensal;

    // Campos auxiliares para gráficos
    private List<String> chartLabels;
    private List<BigDecimal> chartValues;
    private List<String> evolucaoMeses;
    private List<BigDecimal> evolucaoReceitas;
    private List<BigDecimal> evolucaoDespesas;
}
