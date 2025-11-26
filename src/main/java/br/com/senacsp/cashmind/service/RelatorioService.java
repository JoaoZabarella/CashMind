package br.com.senacsp.cashmind.service;

import br.com.senacsp.cashmind.dto.RelatorioDTO;
import br.com.senacsp.cashmind.dto.RelatorioFiltroDTO;
import br.com.senacsp.cashmind.entity.Transacao;
import br.com.senacsp.cashmind.repository.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.UnitValue;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;

@Service
public class RelatorioService {

        @Autowired
        private TransacaoRepository transacaoRepository;

        public RelatorioDTO gerarRelatorio(RelatorioFiltroDTO filtro, String usuarioEmail) {
                LocalDate inicio = filtro.getPeriodoInicio();
                LocalDate fim = filtro.getPeriodoFim();

                if (inicio == null) {
                        inicio = LocalDate.now().withDayOfMonth(1);
                }
                if (fim == null) {
                        fim = LocalDate.now().withDayOfMonth(LocalDate.now().lengthOfMonth());
                }

                List<Transacao> transacoes = transacaoRepository
                                .findByContaUsuarioEmailAndDataBetween(usuarioEmail, inicio, fim);

                // Aplicar filtros adicionais
                if (filtro.getCategoriaId() != null) {
                        transacoes = transacoes.stream()
                                        .filter(t -> t.getCategoria().getId().equals(filtro.getCategoriaId()))
                                        .collect(Collectors.toList());
                }

                if (filtro.getTipo() != null && !filtro.getTipo().isEmpty()) {
                        transacoes = transacoes.stream()
                                        .filter(t -> t.getTipo().equals(filtro.getTipo()))
                                        .collect(Collectors.toList());
                }

                // Cálculos
                BigDecimal totalReceitas = transacoes.stream()
                                .filter(t -> "Receita".equals(t.getTipo()))
                                .map(Transacao::getValor)
                                .reduce(BigDecimal.ZERO, BigDecimal::add);

                BigDecimal totalDespesas = transacoes.stream()
                                .filter(t -> "Despesa".equals(t.getTipo()))
                                .map(Transacao::getValor)
                                .reduce(BigDecimal.ZERO, BigDecimal::add);

                // Distribuição por categoria
                Map<String, BigDecimal> distribuicaoPorCategoria = transacoes.stream()
                                .collect(Collectors.groupingBy(
                                                t -> t.getCategoria().getNome(),
                                                Collectors.reducing(BigDecimal.ZERO, Transacao::getValor,
                                                                BigDecimal::add)));

                // Evolução mensal (últimos 5 meses)
                Map<String, Map<String, BigDecimal>> evolucaoMensal = new LinkedHashMap<>();
                for (int i = 4; i >= 0; i--) {
                        LocalDate mesInicio = LocalDate.now().minusMonths(i).withDayOfMonth(1);
                        LocalDate mesFim = mesInicio.withDayOfMonth(mesInicio.lengthOfMonth());

                        List<Transacao> transacoesMes = transacaoRepository
                                        .findByContaUsuarioEmailAndDataBetween(usuarioEmail, mesInicio, mesFim);

                        BigDecimal receitas = transacoesMes.stream()
                                        .filter(t -> "Receita".equals(t.getTipo()))
                                        .map(Transacao::getValor)
                                        .reduce(BigDecimal.ZERO, BigDecimal::add);

                        BigDecimal despesas = transacoesMes.stream()
                                        .filter(t -> "Despesa".equals(t.getTipo()))
                                        .map(Transacao::getValor)
                                        .reduce(BigDecimal.ZERO, BigDecimal::add);

                        String mesLabel = mesInicio.format(DateTimeFormatter.ofPattern("MMM", new Locale("pt", "BR")));

                        Map<String, BigDecimal> valores = new HashMap<>();
                        valores.put("Receita", receitas);
                        valores.put("Despesa", despesas);

                        evolucaoMensal.put(mesLabel, valores);
                }

                // Preparar dados para gráficos
                List<String> chartLabels = new ArrayList<>(distribuicaoPorCategoria.keySet());
                List<BigDecimal> chartValues = new ArrayList<>(distribuicaoPorCategoria.values());

                List<String> evolucaoMeses = new ArrayList<>(evolucaoMensal.keySet());
                List<BigDecimal> evolucaoReceitas = evolucaoMensal.values().stream()
                                .map(m -> m.get("receitas"))
                                .collect(Collectors.toList());
                List<BigDecimal> evolucaoDespesas = evolucaoMensal.values().stream()
                                .map(m -> m.get("despesas"))
                                .collect(Collectors.toList());

                return RelatorioDTO.builder()
                                .transacoes(transacoes)
                                .totalReceitas(totalReceitas)
                                .totalDespesas(totalDespesas)
                                .distribuicaoPorCategoria(distribuicaoPorCategoria)
                                .evolucaoMensal(evolucaoMensal)
                                .chartLabels(chartLabels)
                                .chartValues(chartValues)
                                .evolucaoMeses(evolucaoMeses)
                                .evolucaoReceitas(evolucaoReceitas)
                                .evolucaoDespesas(evolucaoDespesas)
                                .build();
        }

        public byte[] exportarParaPDF(RelatorioDTO relatorio) {
                try (java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream()) {
                        PdfWriter writer = new PdfWriter(baos);
                        PdfDocument pdf = new PdfDocument(writer);
                        Document document = new Document(pdf);

                        document.add(new Paragraph("Relatório Financeiro - CashMind")
                                        .setFontSize(18).setBold());

                        // Resumo
                        document.add(new Paragraph("Resumo do Período")
                                        .setFontSize(14).setBold().setMarginTop(10));
                        document.add(new Paragraph("Total Receitas: R$ " + relatorio.getTotalReceitas()));
                        document.add(new Paragraph("Total Despesas: R$ " + relatorio.getTotalDespesas()));
                        document.add(new Paragraph(
                                        "Saldo do Período: R$ " + relatorio.getTotalReceitas()
                                                        .subtract(relatorio.getTotalDespesas())));

                        // Tabela
                        document.add(new Paragraph("Transações Detalhadas")
                                        .setFontSize(14).setBold().setMarginTop(20));

                        float[] columnWidths = { 2, 4, 3, 2, 3 };
                        Table table = new Table(columnWidths);
                        table.setWidth(UnitValue.createPercentValue(100));

                        table.addHeaderCell("Data");
                        table.addHeaderCell("Descrição");
                        table.addHeaderCell("Categoria");
                        table.addHeaderCell("Tipo");
                        table.addHeaderCell("Valor");

                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

                        for (Transacao t : relatorio.getTransacoes()) {
                                table.addCell(t.getData().format(formatter));
                                table.addCell(t.getDescricao());
                                table.addCell(t.getCategoria().getNome());
                                table.addCell(t.getTipo());
                                table.addCell("R$ " + t.getValor().toString());
                        }

                        document.add(table);
                        document.close();

                        return baos.toByteArray();
                } catch (Exception e) {
                        throw new RuntimeException("Erro ao gerar PDF", e);
                }
        }

        public byte[] exportarParaExcel(RelatorioDTO relatorio) {
                try (XSSFWorkbook workbook = new XSSFWorkbook();
                                java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream()) {

                        Sheet sheet = workbook.createSheet("Relatório");

                        // Header Row
                        Row headerRow = sheet.createRow(0);
                        String[] columns = { "Data", "Descrição", "Categoria", "Tipo", "Valor" };

                        for (int i = 0; i < columns.length; i++) {
                                Cell cell = headerRow.createCell(i);
                                cell.setCellValue(columns[i]);
                                CellStyle style = workbook.createCellStyle();
                                Font font = workbook.createFont();
                                font.setBold(true);
                                style.setFont(font);
                                cell.setCellStyle(style);
                        }

                        // Data Rows
                        int rowNum = 1;
                        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

                        for (Transacao t : relatorio.getTransacoes()) {
                                Row row = sheet.createRow(rowNum++);

                                row.createCell(0).setCellValue(t.getData().format(formatter));
                                row.createCell(1).setCellValue(t.getDescricao());
                                row.createCell(2).setCellValue(t.getCategoria().getNome());
                                row.createCell(3).setCellValue(t.getTipo());
                                row.createCell(4).setCellValue(t.getValor().doubleValue());
                        }

                        // Auto-size columns
                        for (int i = 0; i < columns.length; i++) {
                                sheet.autoSizeColumn(i);
                        }

                        workbook.write(baos);
                        return baos.toByteArray();
                } catch (Exception e) {
                        throw new RuntimeException("Erro ao gerar Excel", e);
                }
        }
}
