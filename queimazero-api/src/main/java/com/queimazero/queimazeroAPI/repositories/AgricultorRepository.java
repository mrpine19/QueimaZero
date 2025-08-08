package com.queimazero.queimazeroAPI.repositories;

import com.queimazero.queimazeroAPI.models.Agricultor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface AgricultorRepository extends JpaRepository<Agricultor, Long> {

    /**
     * Este método busca agricultores dentro de uma "caixa" geográfica (bounding box).
     * O nome do método é interpretado pelo Spring Data JPA para criar a query:
     * * findBy...                             -> Inicia a query
     * EnderecoAgricultor_LatitudeAgricultor -> Acessa o atributo 'latitudeAgricultor' dentro da entidade 'enderecoAgricultor'
     * Between                             -> Adiciona a condição SQL "BETWEEN ? AND ?" para a latitude
     * And                                 -> Conecta com a próxima condição
     * EnderecoAgricultor_LongitudeAgricultor-> Acessa o atributo 'longitudeAgricultor'
     * Between                             -> Adiciona a condição SQL "BETWEEN ? AND ?" para a longitude
     *
     * @param latMin Latitude mínima da caixa de busca.
     * @param latMax Latitude máxima da caixa de busca.
     * @param lonMin Longitude mínima da caixa de busca.
     * @param lonMax Longitude máxima da caixa de busca.
     * @return Uma lista de agricultores que estão dentro das coordenadas geográficas fornecidas.
     */
    List<Agricultor> findByEnderecoAgricultor_LatitudeAgricultorBetweenAndEnderecoAgricultor_LongitudeAgricultorBetween(
            BigDecimal latMin, BigDecimal latMax, BigDecimal lonMin, BigDecimal lonMax);

}
