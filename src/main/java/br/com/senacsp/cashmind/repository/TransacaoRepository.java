package br.com.senacsp.cashmind.repository;

import br.com.senacsp.cashmind.entity.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TransacaoRepository extends JpaRepository<Transacao, Long> {
    List<Transacao> findByContaUsuarioEmailOrderByDataDesc(String email);

    List<Transacao> findTop10ByContaUsuarioEmailOrderByDataDesc(String email);

    List<Transacao> findByContaUsuarioEmailAndDataBetween(String email, LocalDate inicio, LocalDate fim);
}
