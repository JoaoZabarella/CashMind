package br.com.senacsp.cashmind.controller;

import br.com.senacsp.cashmind.dto.RelatorioDTO;
import br.com.senacsp.cashmind.dto.RelatorioFiltroDTO;
import br.com.senacsp.cashmind.entity.Categoria;
import br.com.senacsp.cashmind.service.CategoriaService;
import br.com.senacsp.cashmind.service.RelatorioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/relatorios")
public class RelatorioController {

    @Autowired
    private RelatorioService relatorioService;

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public String index(Model model, Authentication authentication) {
        List<Categoria> categorias = categoriaService.listarTodas();
        RelatorioFiltroDTO filtro = new RelatorioFiltroDTO();

        // Carregar relatório do mês atual por padrão
        RelatorioDTO relatorio = relatorioService.gerarRelatorio(filtro, authentication.getName());

        model.addAttribute("categorias", categorias);
        model.addAttribute("filtro", filtro);
        model.addAttribute("relatorio", relatorio);

        return "relatorio/index";
    }

    @PostMapping("/gerar")
    public String gerar(@ModelAttribute RelatorioFiltroDTO filtro,
            Model model,
            Authentication authentication) {

        RelatorioDTO relatorio = relatorioService.gerarRelatorio(filtro, authentication.getName());
        List<Categoria> categorias = categoriaService.listarTodas();

        model.addAttribute("relatorio", relatorio);
        model.addAttribute("categorias", categorias);
        model.addAttribute("filtro", filtro);

        return "relatorio/index";
    }

    @GetMapping("/exportar/pdf")
    public ResponseEntity<byte[]> exportarPDF(@ModelAttribute RelatorioFiltroDTO filtro,
            Authentication authentication) {

        RelatorioDTO relatorio = relatorioService.gerarRelatorio(filtro, authentication.getName());
        byte[] pdf = relatorioService.exportarParaPDF(relatorio);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "relatorio.pdf");

        return ResponseEntity.ok().headers(headers).body(pdf);
    }

    @GetMapping("/exportar/excel")
    public ResponseEntity<byte[]> exportarExcel(@ModelAttribute RelatorioFiltroDTO filtro,
            Authentication authentication) {

        RelatorioDTO relatorio = relatorioService.gerarRelatorio(filtro, authentication.getName());
        byte[] excel = relatorioService.exportarParaExcel(relatorio);

        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        headers.setContentDispositionFormData("attachment", "relatorio.xlsx");

        return ResponseEntity.ok().headers(headers).body(excel);
    }
}
