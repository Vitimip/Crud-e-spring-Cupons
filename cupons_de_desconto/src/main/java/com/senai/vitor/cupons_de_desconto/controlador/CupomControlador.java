package com.senai.vitor.cupons_de_desconto.controlador;

import com.senai.vitor.cupons_de_desconto.entidades.Cupom;
import com.senai.vitor.cupons_de_desconto.servicos.CupomServico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cupons")
public class CupomControlador {
    @Autowired
    private CupomServico cupomServico;

    @GetMapping
    public List<Cupom> findAll(){
        return cupomServico.findAll();
    }

    @PostMapping
    public Cupom save(@RequestBody Cupom cupom){
        return cupomServico.save(cupom);
    }

    @PutMapping
    public Cupom update(@RequestBody Cupom cupom){
        return cupomServico.update(cupom);
    }

    @GetMapping("/{id}")
    public Cupom findById(@RequestParam Long id){
        return cupomServico.findById(id);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        cupomServico.deleteById(id);
    }

}
