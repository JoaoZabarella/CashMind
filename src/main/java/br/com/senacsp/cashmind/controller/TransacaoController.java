package br.com.senacsp.cashmind.controller;

import br.com.senacsp.cashmind.dto.TransacaoDTO;
import br.com.senacsp.cashmind.entity.Categoria;
import br.com.senacsp.cashmind.entity.Conta;
import br.com.senacsp.cashmind.entity.Transacao;
import br.com.senacsp.cashmind.service.CategoriaService;
import br.com.senacsp.cashmind.service.ContaService;
import br.com.senacsp.cashmind.service.TransacaoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/transacoes")
public class TransacaoController {

    @Autowired
    private TransacaoService transacaoService;

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private ContaService contaService;

    @GetMapping
    public String listar(Model model, Authentication authentication) {
        String usuarioEmail = authentication.getName();

        List<Transacao> transacoes = transacaoService.listarPorUsuario(usuarioEmail);
        List<Categoria> categorias = categoriaService.listarTodas();
        List<Conta> contas = contaService.listarPorUsuario(usuarioEmail);

        model.addAttribute("transacoes", transacoes);
        model.addAttribute("categorias", categorias);
        model.addAttribute("contas", contas);
        model.addAttribute("transacaoDTO", new TransacaoDTO());

        return "transacao/index";
    }

    @PostMapping
    public String criar(@Valid @ModelAttribute TransacaoDTO dto,
            BindingResult result,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("erro", "Dados inválidos");
            return "redirect:/transacoes";
        }

        transacaoService.criar(dto, authentication.getName());
        redirectAttributes.addFlashAttribute("sucesso", "Transação cadastrada com sucesso!");

        return "redirect:/transacoes";
    }

    @RequestMapping(value = "/{id}/excluir", method = { RequestMethod.GET, RequestMethod.POST })
    public String excluir(@PathVariable Long id,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        try {
            transacaoService.excluir(id, authentication.getName());
            redirectAttributes.addFlashAttribute("sucesso", "Transação excluída com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao excluir transação: " + e.getMessage());
        }

        return "redirect:/transacoes";
    }
}
