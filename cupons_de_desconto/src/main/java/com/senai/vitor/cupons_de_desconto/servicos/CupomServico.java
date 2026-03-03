package com.senai.vitor.cupons_de_desconto.servicos;

import com.senai.vitor.cupons_de_desconto.entidades.Cupom;
import com.senai.vitor.cupons_de_desconto.repositorios.CupomRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CupomServico {
    @Autowired
    private CupomRepositorio cupomRepositorio;

    public Cupom save(Cupom cupom){
        return cupomRepositorio.save(cupom);
    }

    public Cupom findById(Long id){
        return cupomRepositorio.findById(Math.toIntExact(id)).orElse(null);
    }

    public List<Cupom> findAll(){
        return cupomRepositorio.findAll();
    }

    public Cupom update(Cupom cupom){
        return cupomRepositorio.save(cupom);
    }

    public void delete(Cupom cupom){
        cupomRepositorio.delete(cupom);
    }

    public void deleteById(Long id){
        cupomRepositorio.delete(findById(id));
    }
}
