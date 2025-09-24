package com.br.rpatetti.controller;

import com.br.rpatetti.model.Pessoa;
import com.br.rpatetti.service.PessoaService;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import java.io.Serializable;

@ManagedBean
@ViewScoped
public class PessoaController implements Serializable {

    private Pessoa pessoa = new Pessoa();

    @Inject
    private PessoaService pessoaService;

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }

    public void salvar() {
        try {
            pessoaService.salvarPessoa(pessoa);
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Pessoa cadastrada com sucesso"));
            pessoa = new Pessoa(); // limpa formulário
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, e.getMessage(), null));
        }
    }
}
