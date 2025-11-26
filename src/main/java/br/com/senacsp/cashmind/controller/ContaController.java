package br.com.senacsp.cashmind.controller;

import br.com.senacsp.cashmind.dto.ContaDTO;
import br.com.senacsp.cashmind.entity.Conta;
import br.com.senacsp.cashmind.service.ContaService;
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
@RequestMapping("/contas")
public class ContaController {

    @Autowired
    private ContaService contaService;

    @GetMapping
    public String listar(Model model, Authentication authentication) {
        String usuarioEmail = authentication.getName();
        List<Conta> contas = contaService.listarPorUsuario(usuarioEmail);

        model.addAttribute("contas", contas);
        model.addAttribute("contaDTO", new ContaDTO());

        return "conta/index";
    }

    @PostMapping
    public String criar(@Valid @ModelAttribute ContaDTO contaDTO,
            BindingResult result,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            redirectAttributes.addFlashAttribute("erro", "Dados inválidos para criar conta.");
            return "redirect:/contas";
        }

        try {
            contaService.criar(contaDTO, authentication.getName());
            redirectAttributes.addFlashAttribute("sucesso", "Conta criada com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao criar conta: " + e.getMessage());
        }

        return "redirect:/contas";
    }

    @RequestMapping(value = "/{id}/excluir", method = { RequestMethod.GET, RequestMethod.POST })
    public String excluir(@PathVariable Long id,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {
        try {
            contaService.excluir(id, authentication.getName());
            redirectAttributes.addFlashAttribute("sucesso", "Conta excluída com sucesso!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Erro ao excluir conta: " + e.getMessage());
        }

        return "redirect:/contas";
    }
}
