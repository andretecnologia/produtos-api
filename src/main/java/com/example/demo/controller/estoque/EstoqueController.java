package com.example.demo.controller.estoque;

import com.example.demo.Estoque;
import com.example.demo.Filial;
import com.example.demo.Produto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


import java.util.ArrayList;
import java.util.List;

@RestController
public class EstoqueController {

    @GetMapping
    Estoque homemAranha(){


        Produto produto = new Produto();
        produto.setCodigo(1);
        produto.setNome("Perfume black");
        produto.setTipo(1);
        produto.setPreco(10.00);

        Filial filial = new Filial();
        filial.setId(1);
        filial.setNome("SP");


        Estoque estoque = new Estoque(filial,produto,20.0);

        List<Estoque> estoquesDaEmpresaInteira = new ArrayList<>();
        estoquesDaEmpresaInteira.add(estoque);


        System.out.println("Os estoques da empresa no brasil são");
        for(Estoque e : estoquesDaEmpresaInteira){
            return e;
        }

        return new Estoque();

    }



}
