package com.example.demo;

import jakarta.websocket.server.PathParam;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin("*")
@RestController
public class Controller {

    @PutMapping("/produtos/{codigo}")
    public Produto oi(@PathVariable Integer codigo, @RequestBody Produto produtoEnviado){
        produtoEnviado.setCodigo(codigo);
        return produtoEnviado;
    }

    @GetMapping("/mock")
    public List<Produto> blabla() {
        System.out.println("chamou o backend");
        return new ArrayList<>(List.of(new Produto(1, "panela", 20.00, 1)));
    }

    @GetMapping("/produtos")
    public Produto blablabla(@RequestParam Integer tipo){

        Produto nenhum = new Produto();
        nenhum.setNome("nenhum");

        Produto p1 = new Produto();
        p1.setNome("abajour");
        p1.setTipo(1);

        Produto p2 = new Produto();
        p2.setNome("janela");
        p2.setTipo(2);

        if(p1.getTipo().equals(tipo)){
            return p1;
        }else if(p2.getTipo().equals(tipo)){
            return p2;
        } else {
            return nenhum;
        }

    }

    @DeleteMapping("/produtos/{codigo}")
    public Reposta deletaProdutoPorId(@PathVariable Integer codigo){
        // busca produtos pelo id
        // faz a delecao no banco
        return new Reposta( "Deletado com sucesso o " +  codigo);


    }
}
