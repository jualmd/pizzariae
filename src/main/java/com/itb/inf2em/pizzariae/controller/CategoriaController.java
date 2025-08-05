package com.itb.inf2em.pizzariae.controller;


import com.itb.inf2em.pizzariae.model.entity.Categoria;
import com.itb.inf2em.pizzariae.model.entity.Produto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/categoria")
public class CategoriaController {

    private List<Categoria> categorias = new ArrayList<Categoria>();

    @GetMapping
    public List<Categoria> findAllCategorias() {

        Categoria c1 = new Categoria();
        c1.setNome("Pizza de Calabreza");
        c1.setDescricao("Calabreza com muita cebola");
        c1.setId(13);
        c1.setCodStatus();



        Categoria c2 = new Categoria();
        c2.setNome("Pizza de mussarela");
        c2.setDescricao("Mussarela de otima qualidade om azeitonas");
        c2.setId(14);
        c2.setCodStatus();


        categorias.add(c1);
        categorias.add(c2);

        return categorias;







    }
}




