package br.com.senacsp.cashmind.service;

import br.com.senacsp.cashmind.dto.DashboardDTO;
import br.com.senacsp.cashmind.entity.Conta;
import br.com.senacsp.cashmind.entity.Transacao;
import br.com.senacsp.cashmind.repository.ContaRepository;
import br.com.senacsp.cashmind.repository.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DashboardService {

        @Autowired
        private TransacaoRepository transacaoRepository;

        @Autowired
        private ContaRepository contaRepository;

        public DashboardDTO obterDadosDashboard(String usuarioEmail) {
                LocalDate inicioMes = LocalDate.now().withDayOfMonth(1);
                LocalDate fimMes = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth());

                List<Transacao> transacoesMes = transacaoRepository
                                .findByContaUsuarioEmailAndDataBetween(usuarioEmail, inicioMes, fimMes);

                BigDecimal totalReceitas = transacoesMes.stream()
                                .filter(t -> "Receita".equals(t.getTipo()))
                                .map(Transacao::getValor)
                                .reduce(BigDecimal.ZERO, BigDecimal::add);

                BigDecimal totalDespesas = transacoesMes.stream()
                                .filter(t -> "Despesa".equals(t.getTipo()))
                                .map(Transacao::getValor)
                                .reduce(BigDecimal.ZERO, BigDecimal::add);

                BigDecimal saldoTotal = contaRepository.findByUsuarioEmail(usuarioEmail).stream()
                                .map(Conta::getValor)
                                .reduce(BigDecimal.ZERO, BigDecimal::add);

                BigDecimal economiaMes = totalReceitas.subtract(totalDespesas);

                // Distribuição por categoria
                Map<String, BigDecimal> distribuicaoPorCategoria = transacoesMes.stream()
                                .filter(t -> "Despesa".equals(t.getTipo()))
                                .collect(Collectors.groupingBy(
                                                t -> t.getCategoria().getNome(),
                                                Collectors.reducing(BigDecimal.ZERO, Transacao::getValor,
                                                                BigDecimal::add)));

                List<Transacao> ultimasTransacoes = transacaoRepository
                                .findTop10ByContaUsuarioEmailOrderByDataDesc(usuarioEmail);

                // Preparar dados para gráficos
                List<String> chartLabels = new java.util.ArrayList<>(distribuicaoPorCategoria.keySet());
                List<BigDecimal> chartValues = new java.util.ArrayList<>(distribuicaoPorCategoria.values());

                return DashboardDTO.builder()
                                .saldoTotal(saldoTotal)
                                .totalReceitas(totalReceitas)
                                .totalDespesas(totalDespesas)
                                .economiaMes(economiaMes)
                                .distribuicaoPorCategoria(distribuicaoPorCategoria)
                                .ultimasTransacoes(ultimasTransacoes)
                                .chartLabels(chartLabels)
                                .chartValues(chartValues)
                                .build();
        }
}
