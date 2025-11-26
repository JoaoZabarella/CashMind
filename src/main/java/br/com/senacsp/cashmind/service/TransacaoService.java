package br.com.senacsp.cashmind.service;

import br.com.senacsp.cashmind.dto.TransacaoDTO;
import br.com.senacsp.cashmind.entity.Categoria;
import br.com.senacsp.cashmind.entity.Conta;
import br.com.senacsp.cashmind.entity.Transacao;
import br.com.senacsp.cashmind.exception.EntityNotFoundException;
import br.com.senacsp.cashmind.repository.CategoriaRepository;
import br.com.senacsp.cashmind.repository.ContaRepository;
import br.com.senacsp.cashmind.repository.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TransacaoService {

    @Autowired
    private TransacaoRepository transacaoRepository;

    @Autowired
    private ContaRepository contaRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Transactional
    public Transacao criar(TransacaoDTO dto, String usuarioEmail) {
        Conta conta = contaRepository.findById(dto.getContaId())
                .orElseThrow(() -> new EntityNotFoundException("Conta não encontrada"));

        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new EntityNotFoundException("Categoria não encontrada"));

        Transacao transacao = new Transacao();
        transacao.setTipo(dto.getTipo());
        transacao.setDescricao(dto.getDescricao());
        transacao.setValor(dto.getValor());
        transacao.setData(dto.getData());
        transacao.setConta(conta);
        transacao.setCategoria(categoria);

        // Atualizar saldo da conta
        if ("Receita".equals(dto.getTipo())) {
            conta.setValor(conta.getValor().add(dto.getValor()));
        } else {
            conta.setValor(conta.getValor().subtract(dto.getValor()));
        }
        contaRepository.save(conta);

        return transacaoRepository.save(transacao);
    }

    @Transactional
    public void excluir(Long id, String usuarioEmail) {
        Transacao transacao = transacaoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Transação não encontrada"));

        // Verificar se a transação pertence ao usuário
        if (!transacao.getConta().getUsuario().getEmail().equals(usuarioEmail)) {
            throw new SecurityException("Você não tem permissão para excluir esta transação");
        }

        // Reverter saldo
        Conta conta = transacao.getConta();
        if ("Receita".equals(transacao.getTipo())) {
            conta.setValor(conta.getValor().subtract(transacao.getValor()));
        } else {
            conta.setValor(conta.getValor().add(transacao.getValor()));
        }
        contaRepository.save(conta);

        transacaoRepository.delete(transacao);
    }

    public List<Transacao> listarPorUsuario(String usuarioEmail) {
        return transacaoRepository.findByContaUsuarioEmailOrderByDataDesc(usuarioEmail);
    }

    public List<Transacao> listarUltimas(String usuarioEmail, int limit) {
        return transacaoRepository.findTop10ByContaUsuarioEmailOrderByDataDesc(usuarioEmail);
    }
}
