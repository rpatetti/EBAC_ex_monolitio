package com.br.rpatetti.service;

import com.br.rpatetti.model.Pessoa;
import com.br.rpatetti.repository.PessoaRepository;

import javax.ejb.Stateless;
import javax.inject.Inject;

@Stateless
public class PessoaService {

    @Inject
    private PessoaRepository pessoaRepository;

    public String validarNome(String nome) {
        if (nome == null || nome.isEmpty()) {
            return "Nome obrigatório";
        }
        return null;
    }

    public String validarIdade(int idade) {
        if (idade <= 0) {
            return "Idade deve ser maior que zero";
        }
        return null;
    }

    public Pessoa salvarPessoa(Pessoa pessoa) throws Exception {
        String erro = validarNome(pessoa.getNome());
        if (erro != null) throw new Exception(erro);

        erro = validarIdade(pessoa.getIdade());
        if (erro != null) throw new Exception(erro);

        return pessoaRepository.salvar(pessoa);
    }
}
