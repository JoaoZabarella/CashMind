package br.com.senacsp.cashmind.dto;

import br.com.senacsp.cashmind.entity.Transacao;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
@Builder
public class DashboardDTO {
    private BigDecimal saldoTotal;
    private BigDecimal totalReceitas;
    private BigDecimal totalDespesas;
    private BigDecimal economiaMes;
    private Map<String, BigDecimal> distribuicaoPorCategoria;
    private List<Transacao> ultimasTransacoes;

    // Campos auxiliares para gráficos
    private List<String> chartLabels;
    private List<BigDecimal> chartValues;
}
