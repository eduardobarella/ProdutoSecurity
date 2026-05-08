package com.security.produtos.controllers;

import com.security.produtos.models.ProdutoModel;
import com.security.produtos.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/produtos")
public class ProdutoController {
    @Autowired
    private ProdutoService produtoService;
    @GetMapping
    public List<ProdutoModel> findAll(){
        return produtoService.findAll();
    }
    @PostMapping
    public ProdutoModel criarPessoa(@RequestBody ProdutoModel pessoa){
        return produtoService.criarPessoa(pessoa);
    }

}
