package br.com.senacsp.cashmind.config;

import br.com.senacsp.cashmind.entity.Categoria;
import br.com.senacsp.cashmind.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Override
    public void run(String... args) throws Exception {
        if (categoriaRepository.count() == 0) {
            Categoria c1 = new Categoria();
            c1.setNome("Alimentação");

            Categoria c2 = new Categoria();
            c2.setNome("Transporte");

            Categoria c3 = new Categoria();
            c3.setNome("Moradia");

            Categoria c4 = new Categoria();
            c4.setNome("Lazer");

            Categoria c5 = new Categoria();
            c5.setNome("Saúde");

            Categoria c6 = new Categoria();
            c6.setNome("Salário");

            Categoria c7 = new Categoria();
            c7.setNome("Investimentos");

            Categoria c8 = new Categoria();
            c8.setNome("Outros");

            categoriaRepository.saveAll(Arrays.asList(c1, c2, c3, c4, c5, c6, c7, c8));
            System.out.println("Categorias iniciais cadastradas com sucesso!");
        }
    }
}
