package br.com.senacsp.cashmind.service;

import br.com.senacsp.cashmind.entity.Conta;
import br.com.senacsp.cashmind.repository.ContaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContaService {

    @Autowired
    private ContaRepository contaRepository;

    @Autowired
    private br.com.senacsp.cashmind.repository.UsuarioRepository usuarioRepository;

    public List<Conta> listarPorUsuario(String email) {
        return contaRepository.findByUsuarioEmail(email);
    }

    public void criar(br.com.senacsp.cashmind.dto.ContaDTO dto, String email) {
        br.com.senacsp.cashmind.entity.Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Conta conta = new Conta();
        conta.setNome(dto.getNome());
        conta.setTipo("Conta Corrente"); // Default type
        conta.setValor(dto.getValor()); // Initial balance
        conta.setUsuario(usuario);

        contaRepository.save(conta);
    }

    public void excluir(Long id, String email) {
        Conta conta = contaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Conta não encontrada"));

        if (!conta.getUsuario().getEmail().equals(email)) {
            throw new RuntimeException("Acesso negado");
        }

        contaRepository.delete(conta);
    }
}
