package com.senai.vitor.cupons_de_desconto.repositorios;

import com.senai.vitor.cupons_de_desconto.entidades.Cupom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CupomRepositorio extends JpaRepository<Cupom, Integer> {

}
