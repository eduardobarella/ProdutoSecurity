package com.security.produtos.services;

import com.security.produtos.models.ProdutoModel;
import com.security.produtos.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public class ProdutoService {
    @Autowired
    ProdutoRepository produtoRepository;

    public List<ProdutoModel> findAll() {
        return produtoRepository.findAll();
    }

    public ProdutoModel criarPessoa(ProdutoModel produtoModel) {
        return produtoRepository.save(produtoModel);
    }
}
