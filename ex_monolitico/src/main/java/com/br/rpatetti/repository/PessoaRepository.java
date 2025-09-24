package com.br.rpatetti.repository;

import com.br.rpatetti.model.Pessoa;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

@Stateless
public class PessoaRepository {

    @PersistenceContext(unitName = "meuPU")
    private EntityManager em;

    @Transactional
    public Pessoa salvar(Pessoa pessoa) {
        em.persist(pessoa);
        return pessoa;
    }

    public List<Pessoa> listarTodas() {
        return em.createQuery("FROM Pessoa", Pessoa.class).getResultList();
    }

    public Pessoa encontrarPorId(Long id) {
        return em.find(Pessoa.class, id);
    }
}
