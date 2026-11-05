/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package Portafolio_JavierRetanaGarcia.repository;

import Portafolio_JavierRetanaGarcia.domain.Producto;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository
        extends JpaRepository<Producto, Long> {

    // CONSULTA DERIVADA
    List<Producto> findByPrecioBetweenOrderByPrecioAsc(
            BigDecimal precioInf,
            BigDecimal precioSup
    );

    // CONSULTA JPQL
    @Query("SELECT p FROM Producto p "
            + "WHERE p.precio BETWEEN :precioInf AND :precioSup "
            + "ORDER BY p.precio ASC")
    List<Producto> consultaJPQL(
            @Param("precioInf") BigDecimal precioInf,
            @Param("precioSup") BigDecimal precioSup
    );

    // CONSULTA SQL NATIVA
    @Query(
            nativeQuery = true,
            value = "SELECT * FROM producto p "
            + "WHERE p.precio BETWEEN :precioInf AND :precioSup "
            + "ORDER BY p.precio ASC"
    )
    List<Producto> consultaSQL(
            @Param("precioInf") BigDecimal precioInf,
            @Param("precioSup") BigDecimal precioSup
    );

    @Query("SELECT p FROM Producto p "
            + "WHERE LOWER(p.descripcion) LIKE "
            + "LOWER(CONCAT('%', :descripcion, '%')) "
            + "ORDER BY p.descripcion ASC")
    List<Producto> buscarPorDescripcion(
            @Param("descripcion") String descripcion
    );
}
