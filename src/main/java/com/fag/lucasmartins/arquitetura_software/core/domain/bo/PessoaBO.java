package com.fag.lucasmartins.arquitetura_software.core.domain.bo;

import java.time.LocalDate;
import java.time.Period;
import java.util.UUID;

import com.fag.lucasmartins.arquitetura_software.core.domain.exceptions.DomainException;

public class PessoaBO {

    private UUID id;
    private String nomeCompleto;
    private String cpf;
    private LocalDate dataNascimento;
    private String email;
    private String telefone;

    public PessoaBO(UUID id, String nomeCompleto, String cpf, LocalDate dataNascimento, String email, String telefone) {
        this.id = id == null ? UUID.randomUUID() : id;
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.telefone = telefone;

        validarMaioridade();
        validarCpf();
        validarEmail();
        validarTelefone();
    }

    private void validarMaioridade() {
        if (dataNascimento == null || Period.between(dataNascimento, LocalDate.now()).getYears() < 18) {
            throw new DomainException("O cliente deve ter no mínimo 18 anos.");
        }
    }

    private void validarCpf() {
        if (cpf == null || cpf.length() != 11) {
            throw new DomainException("O CPF é obrigatório e deve ter 11 caracteres.");
        }
    }

    private void validarEmail() {
        if (email == null || !email.contains("@")) {
            throw new DomainException("O e-mail é obrigatório e deve ser válido (conter @).");
        }
    }

    private void validarTelefone() {
        if (telefone == null || telefone.length() != 11) {
            throw new DomainException("O telefone deve possuir 11 caracteres (somente números).");
        }
    }

    public UUID getId() { return id; }
    public String getNomeCompleto() { return nomeCompleto; }
    public String getCpf() { return cpf; }
    public LocalDate getDataNascimento() { return dataNascimento; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }
}