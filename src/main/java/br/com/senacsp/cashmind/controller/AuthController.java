package br.com.senacsp.cashmind.controller;

import br.com.senacsp.cashmind.config.JwtService;
import br.com.senacsp.cashmind.dto.AuthResponseDTO;
import br.com.senacsp.cashmind.dto.LoginRequestDTO;
import br.com.senacsp.cashmind.dto.RefreshTokenRequestDTO;
import br.com.senacsp.cashmind.entity.Usuario;
import br.com.senacsp.cashmind.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import br.com.senacsp.cashmind.dto.UsuarioDTO;
import br.com.senacsp.cashmind.exception.BusinessException;

import java.util.ArrayList;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/login")
    public String loginPage() {
        return "auth/login";
    }

    @PostMapping("/signin")
    public String signin(@RequestParam("username") String email,
            @RequestParam("password") String password,
            jakarta.servlet.http.HttpServletResponse response,
            RedirectAttributes redirectAttributes) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, password));

            Usuario usuario = usuarioService.buscarPorEmail(email);
            UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                    usuario.getEmail(), usuario.getSenha(),
                    java.util.Collections.singletonList(
                            new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_USER")));

            String accessToken = jwtService.generateAccessToken(userDetails);

            // Create Cookie
            jakarta.servlet.http.Cookie cookie = new jakarta.servlet.http.Cookie("accessToken", accessToken);
            cookie.setHttpOnly(true);
            cookie.setSecure(false); // Set to true in production (HTTPS)
            cookie.setPath("/");
            cookie.setMaxAge(24 * 60 * 60); // 1 day
            response.addCookie(cookie);

            return "redirect:/dashboard";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("erro", "Usuário ou senha inválidos.");
            return "redirect:/auth/login?error";
        }
    }

    @PostMapping("/login") // Keep for API usage if needed, or remove. Keeping for now but avoiding
                           // conflict.
    @ResponseBody
    public ResponseEntity<AuthResponseDTO> loginApi(@RequestBody @Valid LoginRequestDTO request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getSenha()));

        Usuario usuario = usuarioService.buscarPorEmail(request.getEmail());
        UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                usuario.getEmail(), usuario.getSenha(),
                java.util.Collections.singletonList(
                        new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_USER")));

        String accessToken = jwtService.generateAccessToken(userDetails);
        String refreshToken = jwtService.generateRefreshToken(userDetails);

        return ResponseEntity.ok(new AuthResponseDTO(accessToken, refreshToken));
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("usuarioDTO", new UsuarioDTO());
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute UsuarioDTO usuarioDTO,
            BindingResult result,
            RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "auth/register";
        }

        try {
            usuarioService.registrar(usuarioDTO);
            redirectAttributes.addFlashAttribute("sucesso", "Cadastro realizado com sucesso! Faça login.");
            return "redirect:/auth/login";
        } catch (BusinessException e) {
            result.rejectValue("email", "error.usuarioDTO", e.getMessage());
            return "auth/register";
        }
    }

    @PostMapping("/refresh")
    @ResponseBody
    public ResponseEntity<AuthResponseDTO> refreshToken(@RequestBody RefreshTokenRequestDTO request) {
        String userEmail = jwtService.extractUsername(request.getRefreshToken());
        Usuario usuario = usuarioService.buscarPorEmail(userEmail);

        UserDetails userDetails = new org.springframework.security.core.userdetails.User(
                usuario.getEmail(), usuario.getSenha(), new ArrayList<>());

        if (jwtService.isTokenValid(request.getRefreshToken(), userDetails)) {
            String newAccessToken = jwtService.generateAccessToken(userDetails);
            return ResponseEntity.ok(new AuthResponseDTO(newAccessToken, request.getRefreshToken()));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
}
