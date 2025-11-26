package br.com.senacsp.cashmind.controller;

import br.com.senacsp.cashmind.dto.DashboardDTO;
import br.com.senacsp.cashmind.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping
    public String dashboard(Model model, Authentication authentication) {
        String usuarioEmail = authentication.getName();
        DashboardDTO dados = dashboardService.obterDadosDashboard(usuarioEmail);

        model.addAttribute("dados", dados);
        model.addAttribute("usuarioNome", authentication.getName());

        return "dashboard/index";
    }
}
