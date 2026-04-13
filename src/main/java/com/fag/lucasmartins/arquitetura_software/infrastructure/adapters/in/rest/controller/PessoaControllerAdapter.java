package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.service.PessoaServicePort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto.PessoaDTO;

@RestController
@RequestMapping("/pessoas")
public class PessoaControllerAdapter {

    private final PessoaServicePort servicePort;

    public PessoaControllerAdapter(PessoaServicePort servicePort) {
        this.servicePort = servicePort;
    }

    @PostMapping
    public ResponseEntity<PessoaBO> criar(@RequestBody PessoaDTO dto) {
        PessoaBO bo = new PessoaBO(
                null, 
                dto.getNomeCompleto(),
                dto.getCpf(),
                dto.getDataNascimento(),
                dto.getEmail(),
                dto.getTelefone()
        );

        PessoaBO salvo = servicePort.criarPessoa(bo);
        return ResponseEntity.ok(salvo);
    }
}